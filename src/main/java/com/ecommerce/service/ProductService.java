package com.ecommerce.service;

import java.util.*;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.entity.ProductEntity;
import com.ecommerce.repo.ProductRepo;
@Service
public class ProductService {
	
	@Autowired
	private ProductRepo repo;
	public ProductEntity saveProduct(ProductEntity prod) {
		return repo.save(prod);
	}
	public List<ProductEntity> showProducts(){
		return repo.findAll();
		
	}
	public ProductEntity getProduct(int id){
		return repo.findById(id).orElse(null) ;
		
	}
	public void removeProduct(int id) {
		repo.deleteById(id);
	}
	public ProductEntity editProduct(int id,ProductEntity newproduct) {
		ProductEntity prod=repo.findById(id).orElse(null);
		prod.setPid(newproduct.getPid());
		prod.setPname(newproduct.getPname());
		prod.setPimage(newproduct.getPimage());
		prod.setPqty(newproduct.getPqty());
		prod.setPprice(newproduct.getPprice());
		
		
		return repo.save(prod);
		
	}

}
