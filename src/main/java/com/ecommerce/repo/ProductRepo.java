package com.ecommerce.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.entity.ProductEntity;
@Repository

public interface ProductRepo extends JpaRepository<ProductEntity,Integer>{

}
