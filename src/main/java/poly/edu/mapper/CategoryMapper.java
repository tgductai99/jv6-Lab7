package poly.edu.mapper;

import poly.edu.dto.CategoryDTO;
import poly.edu.entity.Category;

public class CategoryMapper {

    public static CategoryDTO toDTO(Category c) {
        if (c == null) return null;
        return new CategoryDTO(c.getId(), c.getName());
    }

    public static Category toEntity(CategoryDTO dto) {
        if (dto == null) return null;

        Category c = new Category();
        c.setId(dto.getId());
        c.setName(dto.getName());
        return c;
    }
}