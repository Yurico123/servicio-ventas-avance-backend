package com.ventas.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ventas.dto.DetallePedidoDTO;
import com.ventas.dto.PedidoDetalleResponseDTO;
import com.ventas.dto.VentaRequestDTO;
import com.ventas.dto.VentaResponseDTO;
import com.ventas.feign.ClienteDTO;
import com.ventas.feign.ClienteFeignClient;
import com.ventas.feign.ProductoFeignClient;
import com.ventas.model.DetallePedidos;
import com.ventas.model.Pedidos;
import com.ventas.repository.DetallePedidoRepository;
import com.ventas.repository.PedidoRespository;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class VentaService {

		@Autowired
		private PedidoRespository pedidoRepository;
		
		@Autowired
		private DetallePedidoRepository detalleRepository;
		
		@Autowired
		private ProductoFeignClient productoFeign;
		
		@Autowired
		private ClienteFeignClient clienteFeign;
		
		public VentaResponseDTO registrarVenta(VentaRequestDTO request) {

	        validarRequest(request);
	        validarCliente(request.getIdCliente());

	        Pedidos pedido = crearPedido(request);
	        pedido = pedidoRepository.save(pedido);

	        procesarDetalles(request.getDetallePedido(), pedido);

	        return construirRespuesta(pedido);
	    }
		
		public PedidoDetalleResponseDTO obtenerPedido(Integer idPedido) {

	        Pedidos pedido = buscarPedido(idPedido);

	        List<DetallePedidos> detalles =
	                detalleRepository.findByIdPedido(idPedido);

	        return mapearResponse(pedido, detalles);
	    }
		
		public List<Pedidos> listarPedidos(){
			
			return pedidoRepository.findAll();
		}
		
		public VentaResponseDTO anularPedido(Integer idPedido) {

	        Pedidos pedido = buscarPedido(idPedido);

	        pedido.setEstado("ANULADO");
	        pedidoRepository.save(pedido);

	        return new VentaResponseDTO(
	                pedido.getId(),
	                pedido.getFechaPedido(),
	                pedido.getEstado(),
	                "Pedido anulado correctamente"
	        );
	    }
		private void validarRequest(VentaRequestDTO request) {
			if(request.getDetallePedido() == null || request.getDetallePedido().isEmpty()){
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Debe registrar al menos un producto");
			}
		}
		
		private void validarCliente(Integer idCliente) {
			ClienteDTO cliente= obtenerCliente(idCliente);
			
			if(cliente == null) {
				throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no existe");
			}
			
			if (Boolean.FALSE.equals(cliente.getEstado())) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cliente inactivo");
			}
		}
		
		private void validarProducto(Integer idProducto) {
		    productoFeign.getProducto(idProducto);
		}
		
		private Integer consultarStock(Integer idProducto) {
		    return productoFeign.consultarStock(idProducto);
		}
		
		private void validarStock(Integer idProducto, Integer cantidad) {
			
			Integer stock = consultarStock(idProducto);
			
			if (stock < cantidad) {
				throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Stock insuficiente para producto ID" + idProducto);
			}
		}
		
		private void descontarStock(DetallePedidoDTO dto) {
			productoFeign.restaStock(dto.getIdProducto(), dto.getCantidad());
		}
		
		private void procesarDetalles(List<DetallePedidoDTO> detalles, Pedidos pedido) {
			
			int index =1;
			
			for (DetallePedidoDTO dto : detalles) {
				
				validarStock(dto.getIdProducto(),
							dto.getCantidad());
				
				descontarStock(dto);
				
				guardarDetalle(dto, pedido, index);
				
				index++;
			}
		}
		
		private ClienteDTO obtenerCliente(Integer idCliente) {
			return clienteFeign.getCliente(idCliente);
		}
		
		
		private Pedidos crearPedido(VentaRequestDTO request) {

	        Pedidos pedido = new Pedidos();
	        pedido.setIdCliente(request.getIdCliente());
	        pedido.setIdSucursal(request.getIdSucursal());
	        pedido.setIdEmpleado(request.getIdEmpleado());
	        pedido.setFechaPedido(LocalDate.now());
	        pedido.setEstado("REGISTRADO");

	        return pedido;
	    }
		
		private void guardarDetalle(DetallePedidoDTO dto, Pedidos pedido, int index) {

			DetallePedidos detalle = new DetallePedidos();
			detalle.setIdPedido(pedido.getId());
	        detalle.setIdProducto(dto.getIdProducto());
	        detalle.setCantidad(dto.getCantidad());
	        detalle.setEstado(true);
	        
	        detalle.setIdItem(index);

	        detalleRepository.save(detalle);
	    }
		
		private Pedidos buscarPedido(Integer idPedido) {

	        return pedidoRepository.findById(idPedido)
	                .orElseThrow(() -> new ResponseStatusException(
	                        HttpStatus.NOT_FOUND,
	                        "Pedido no encontrado"
	                ));
	    }
		
		private PedidoDetalleResponseDTO mapearResponse(
	            Pedidos pedido,
	            List<DetallePedidos> detalles) {

	        PedidoDetalleResponseDTO response = new PedidoDetalleResponseDTO();

	        response.setIdPedido(pedido.getId());
	        response.setIdCliente(pedido.getIdCliente());
	        response.setIdSucursal(pedido.getIdSucursal());
	        response.setIdEmpleado(pedido.getIdEmpleado());
	        response.setFechaPedido(pedido.getFechaPedido());
	        response.setEstado(pedido.getEstado());

	        List<DetallePedidoDTO> lista = detalles.stream().map(det -> {
	            DetallePedidoDTO dto = new DetallePedidoDTO();
	            dto.setIdProducto(det.getIdProducto());
	            dto.setCantidad(det.getCantidad());
	            return dto;
	        }).toList();

	        response.setDetallePedido(lista);

	        return response;
	    }
		
		private VentaResponseDTO construirRespuesta(Pedidos pedido) {

	        return new VentaResponseDTO(
	                pedido.getId(),
	                pedido.getFechaPedido(),
	                pedido.getEstado(),
	                "Venta registrada correctamente"
	        );
	    }			
}
