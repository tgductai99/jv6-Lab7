package poly.edu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import poly.edu.dto.ProductDTO;
import poly.edu.entity.Product;

public interface ProductService {
	List<ProductDTO> findAll();
	ProductDTO findById(Long id);
	ProductDTO create(ProductDTO dto);
	ProductDTO update(ProductDTO dto);
	void deleteById(Long id);
}
