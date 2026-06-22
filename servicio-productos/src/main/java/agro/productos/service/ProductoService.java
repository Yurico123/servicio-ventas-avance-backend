package agro.productos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import agro.productos.client.CategoriaClient;
import agro.productos.client.MarcaClient;
import agro.productos.dto.CategoriaDto;
import agro.productos.dto.MarcaDto;
import agro.productos.dto.ProductoDto;
import agro.productos.mapper.ProductoMapper;
import agro.productos.model.Producto;
import agro.productos.repository.ProductoRepository;
import jakarta.transaction.Transactional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class ProductoService extends BaseService<Producto, ProductoDto, Integer> {

    private final MarcaClient marcaClient;
    private final CategoriaClient categoriaClient;

    public ProductoService(
            ProductoRepository repository,
            ProductoMapper mapper,
            MarcaClient marcaClient,
            CategoriaClient categoriaClient) {

        super(repository, mapper);
        this.marcaClient = marcaClient;
        this.categoriaClient = categoriaClient;
    }

    @Override
    protected void updateEntity(Producto entity, ProductoDto dto) {
        entity.setDescripcion(dto.getDescripcion());
        entity.setEstado(dto.getEstado());
        entity.setPrecioUnitario(dto.getPrecioUnitario());
        entity.setStock(dto.getStock());
        entity.setIdMarca(dto.getIdMarca());
        entity.setIdCategoria(dto.getIdCategoria());
    }

    @Override
    public ProductoDto create(ProductoDto dto) {
        ProductoDto guardado = super.create(dto);
        return completarDescripciones(guardado);
    }

    @Override
    public ProductoDto update(Integer id, ProductoDto dto) {
        ProductoDto actualizado = super.update(id, dto);
        return completarDescripciones(actualizado);
    }

    @Override
    public ProductoDto get(Integer id) {
        ProductoDto dto = super.get(id);
        return completarDescripciones(dto);
    }

    @Override
    public List<ProductoDto> getAll() {
        return super.getAll()
                .stream()
                .map(this::completarDescripciones)
                .toList();
    }
    @Override
    public Page<ProductoDto> getAllActives(Pageable pageable) {
        return repository.findByEstadoTrue(pageable)
                .map(mapper::toDto)
                .map(this::completarDescripciones);
    }

    private ProductoDto completarDescripciones(ProductoDto dto) {
        if (dto == null) return null;

        if (dto.getIdMarca() != null) {
            MarcaDto marca = marcaClient.buscarPorId(dto.getIdMarca());
            if (marca != null) {
                dto.setMarcaDescripcion(marca.getDescripcion());
            }
        }

        if (dto.getIdCategoria() != null) {
            CategoriaDto categoria = categoriaClient.buscarPorId(dto.getIdCategoria());
            if (categoria != null) {
                dto.setCategoriaDescripcion(categoria.getDescripcion());
            }
        }

        return dto;
    }
    
    public Integer consultarStock(Integer idProducto) {

        Producto producto = repository.findById(idProducto)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        return producto.getStock();
    }
    
    @Transactional
    public void descontarStock(Integer idProducto, Integer cantidad) {

        Producto producto = repository.findById(idProducto)
                .orElseThrow(() ->
                        new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < cantidad) {
            throw new RuntimeException(
                    "Stock insuficiente para el producto "
                    + producto.getDescripcion());
        }

        producto.setStock(producto.getStock() - cantidad);

        repository.save(producto);
    }
}