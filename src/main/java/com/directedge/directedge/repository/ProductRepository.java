package com.directedge.directedge.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.directedge.directedge.model.Product;

//this is the helper that talks to the database
//it's empty because the spring writes the code for me
//it already knows how to save, find and delete
public interface ProductRepository extends JpaRepository<Product, Long> {
}
