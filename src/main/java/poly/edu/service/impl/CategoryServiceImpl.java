package poly.edu.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import poly.edu.dao.CategoryRepository;
import poly.edu.dto.CategoryDTO;
import poly.edu.entity.Category;
import poly.edu.mapper.CategoryMapper;
import poly.edu.mapper.ProductMapper;
import poly.edu.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

	@Autowired
	CategoryRepository dao;

	@Override
	public List<CategoryDTO> findAll() {
		return dao.findAll().stream().map(CategoryMapper::toDTO).toList();
	}

	@Override
	public CategoryDTO findById(Long id) {
		return CategoryMapper.toDTO(dao.findById(id).orElse(null));
	}

	@Override
	public CategoryDTO create(CategoryDTO dto) {

		Category c = CategoryMapper.toEntity(dto);

		c = dao.save(c);
		return CategoryMapper.toDTO(c);
	}

	@Override
    public CategoryDTO update(CategoryDTO dto) {
        Category c = dao.findById(dto.getId()).orElse(null);
        if (c == null) return null;

        c.setName(dto.getName());

        c = dao.save(c);
        return CategoryMapper.toDTO(c);
    }

    @Override
    public void deleteById(Long id) {
        dao.deleteById(id);
    }

}
