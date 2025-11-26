package com.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.project.Model.Product;
import com.project.Service.ProductService;

@RestController
@RequestMapping("/api/v1/products")
public class ProductContoller {
	
	@Autowired
	private ProductService productService;
	
	@PostMapping("/create")
	ResponseEntity<Product> createProducts(@RequestBody Product product){
		return new ResponseEntity<>(productService.createProduct(product),HttpStatus.CREATED);
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<Product> getById(@PathVariable Long id) {
	    try {
	        Product createdProduct = productService.getById(id);
	        return new ResponseEntity<>(createdProduct, HttpStatus.OK);
	    } catch (RuntimeException exception) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	    }
	}
	
	@PutMapping("/id/{id}")
	public ResponseEntity<Product> updateproduct(@PathVariable Long id){
		return ResponseEntity.ok(productService.updateById(id));
	}
	
	
	
	
	@DeleteMapping("/id/{id}")
	public String deleteproduct(@PathVariable Long id){
		 productService.deleteById(id);
		 return "Deleted Successfully";
	}
	
	@GetMapping("/All")
	public ResponseEntity<List<Product>> getAllProducts(){
		return ResponseEntity.ok(productService.getAllProducts());
	}
	
	@GetMapping("/ByPage")
	public ResponseEntity<Page<Product>> getByPage(@RequestParam int page,@RequestParam int size){
		return ResponseEntity.ok(productService.getByPage(page,size));
	}
	
	@GetMapping("/ByFilterPage")
	public ResponseEntity<Page<Product>> getFilterByPage(@RequestParam int page,@RequestParam int size,
			@RequestParam(required=false) String category,@RequestParam(required=false) Long price,
			@RequestParam(required=false,defaultValue="id") String sortBy,@RequestParam(required=false,defaultValue="asc") String sortDir){
		return ResponseEntity.ok(productService.sortBypage(page, size, sortBy, sortDir, category, price));
	}
	


}
