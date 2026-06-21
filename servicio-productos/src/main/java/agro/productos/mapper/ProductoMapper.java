package agro.productos.mapper;

import org.springframework.stereotype.Component;

import agro.productos.dto.ProductoDto;
import agro.productos.model.Producto;

@Component
public class ProductoMapper implements BaseMapper<Producto, ProductoDto> {

    @Override
    public ProductoDto toDto(Producto entity) {
        ProductoDto dto = new ProductoDto();

        dto.setId(entity.getId());
        dto.setDescripcion(entity.getDescripcion());
        dto.setEstado(entity.getEstado());
        dto.setPrecioUnitario(entity.getPrecioUnitario());
        dto.setStock(entity.getStock());
        dto.setIdMarca(entity.getIdMarca());
        dto.setIdCategoria(entity.getIdCategoria());

        return dto;
    }

    @Override
    public Producto toEntity(ProductoDto dto) {
        Producto entity = new Producto();

        entity.setId(dto.getId());
        entity.setDescripcion(dto.getDescripcion());
        entity.setEstado(dto.getEstado());
        entity.setPrecioUnitario(dto.getPrecioUnitario());
        entity.setStock(dto.getStock());
        entity.setIdMarca(dto.getIdMarca());
        entity.setIdCategoria(dto.getIdCategoria());

        return entity;
    }
}