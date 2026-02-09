package com.practice.spring.ModuleThree.controller;

import com.practice.spring.ModuleThree.entity.ProductEntity;
import com.practice.spring.ModuleThree.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/api/products")
public class ProductController {

    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping(path = "/all")
    public List<ProductEntity> getAllProductsOrderedByPrice(){
        return productRepository.findAllProductsByOrderByPriceDesc();
    }

    @GetMapping(path = "/sort")
    public List<ProductEntity> getAllProducts(@RequestParam(defaultValue = "id") String sortBy){
        return productRepository.findAll(Sort.by(Sort.Direction.DESC,sortBy,"price"));
    }

    @GetMapping(path = "/page")
    public List<ProductEntity> getProductsAsPage(@RequestParam(defaultValue = "0") Integer page){

        Pageable pageable = PageRequest.of(page, 5, Sort.by("price"));
      //  return productRepository.findAll(pageable);
        return productRepository.findAll(pageable).getContent();
    }
}
