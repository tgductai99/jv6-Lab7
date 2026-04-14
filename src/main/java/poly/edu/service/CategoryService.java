package poly.edu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import poly.edu.dto.CategoryDTO;
import poly.edu.entity.Category;

@Service
public interface CategoryService {
	List<CategoryDTO> findAll();
	CategoryDTO findById(Long id);
	CategoryDTO create(CategoryDTO dto);
	CategoryDTO update(CategoryDTO dto);
	void deleteById(Long id);
}
