package poly.edu.mapper;

import poly.edu.dto.ProductDTO;
import poly.edu.entity.Product;

public class ProductMapper {

    public static ProductDTO toDTO(Product p) {
        if (p == null) return null;

        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setDate(p.getDate());

        if (p.getCategory() != null) {
            dto.setCategoryId(p.getCategory().getId());
            dto.setCategoryName(p.getCategory().getName());
        }

        return dto;
    }

    public static Product toEntity(ProductDTO dto) {
        Product p = new Product();
        p.setId(dto.getId());
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setDate(dto.getDate());
        return p;
    }
}