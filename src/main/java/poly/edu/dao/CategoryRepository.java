package poly.edu.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import poly.edu.entity.Category;
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long>{

}
