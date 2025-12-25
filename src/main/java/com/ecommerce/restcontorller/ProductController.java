package com.ecommerce.restcontorller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.entity.ProductEntity;
import com.ecommerce.service.ProductService;

@CrossOrigin(origins="*")

@RestController
public class ProductController {
	@Autowired
	private ProductService pre;
	@GetMapping("/")
	public List<ProductEntity> getProducts(){
		return pre.showProducts();
		
	}
	@GetMapping("/product/{id}")
	public ProductEntity getProduct(@PathVariable int id) {
		return pre.getProduct(id);
		
	}
	@PostMapping("/saveproduct")
	public ProductEntity register(@RequestBody ProductEntity prod) {
		return pre.saveProduct(prod);
	}
	@PutMapping("/editproduct/{id}")
	public ProductEntity modify(@PathVariable int id,@RequestBody ProductEntity product) {
		
		return pre.editProduct(id, product) ;
		
	}
	
	@DeleteMapping("/delproduct/{id}")
	public void deleteProduct(@PathVariable int id) {
		pre.removeProduct(id);
		
	}
	
}
