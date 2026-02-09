package com.practice.spring.ModuleThree.repository;

import com.practice.spring.ModuleThree.entity.ProductEntity;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
    List<ProductEntity>  findAllProductsByOrderByPriceDesc();

    List<ProductEntity> findAll(Sort sort);
}
