package poly.edu.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import poly.edu.dao.CategoryRepository;
import poly.edu.dao.ProductRepository;
import poly.edu.dto.ProductDTO;
import poly.edu.entity.Product;
import poly.edu.mapper.ProductMapper;
import poly.edu.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    ProductRepository dao;

    @Autowired
    CategoryRepository categoryRepo;

    @Override
    public List<ProductDTO> findAll() {
        return dao.findAll().stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    @Override
    public ProductDTO findById(Long id) {
        return ProductMapper.toDTO(
            dao.findById(id).orElse(null)
        );
    }

    @Override
    public ProductDTO create(ProductDTO dto) {

        Product p = ProductMapper.toEntity(dto);

        if (dto.getCategoryId() != null) {
            p.setCategory(
                categoryRepo.findById(dto.getCategoryId()).orElse(null)
            );
        }

        p = dao.save(p);

        return ProductMapper.toDTO(p);
    }

    @Override
    public ProductDTO update(ProductDTO dto) {

        Product p = dao.findById(dto.getId()).orElse(null);

        if (p == null) return null;

        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setDate(dto.getDate());

        if (dto.getCategoryId() != null) {
            p.setCategory(
                categoryRepo.findById(dto.getCategoryId()).orElse(null)
            );
        }

        p = dao.save(p);

        return ProductMapper.toDTO(p);
    }

    @Override
    public void deleteById(Long id) {
        dao.deleteById(id);
    }
}