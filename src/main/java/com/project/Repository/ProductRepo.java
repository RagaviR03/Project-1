package com.project.Repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.project.Model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long>{
	
	Page<Product> findByCategoryAndPrice(String category,Long price,Pageable pageable);
	
	Page<Product> findByCategory(String category,Pageable pageable);
	
	Page<Product> findByPrice(Long price,Pageable pageable);
	

}
