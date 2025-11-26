package com.project.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.project.Model.Product;
import com.project.Repository.ProductRepo;

@Service
public class ProductService {
	
	@Autowired
	private ProductRepo productRepo;
	
	public Product createProduct(Product product) {
		return productRepo.save(product);
	}
	
	public Product getById(Long id) {
		return productRepo.findById(id).orElseThrow(()-> new RuntimeException("Product not found..!"));
	}
	
	public Product updateById(Long id) {
		return productRepo.save(getById(id));
	}
	
	public void deleteById(Long id) {
		 productRepo.deleteById(id); 
	}
	
	public List<Product> getAllProducts(){
		return productRepo.findAll();
	}
	
	public Page<Product> getByPage(int page,int size){
		PageRequest pageable = PageRequest.of(page, size);
		return productRepo.findAll(pageable);
	}
	
	public Page<Product> sortBypage(int page,int size,String sortBy,String sortDir,String category,Long price){
		
		Sort sort=sortDir.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():
			Sort.by(sortBy).descending();
	
		Pageable pageable;
		
		if(sortBy!=null && sortDir!=null) {
			
			pageable=PageRequest.of(page, size,sort);
		}else {
			pageable=PageRequest.of(page, size);
		}
		
		if (category != null && price != null) {
	        return productRepo.findByCategoryAndPrice(category, price, pageable);
	    } else if (category != null) {
	        return productRepo.findByCategory(category, pageable);
	    } else if (price != null) {
	        return productRepo.findByPrice(price, pageable);
	    }
		
		return productRepo.findAll(pageable);
	}

}
