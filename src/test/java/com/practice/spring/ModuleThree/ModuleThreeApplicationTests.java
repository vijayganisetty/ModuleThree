package com.practice.spring.ModuleThree;

import com.practice.spring.ModuleThree.entity.ProductEntity;
import com.practice.spring.ModuleThree.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
class ModuleThreeApplicationTests {


	@Autowired
	ProductRepository productRepository;

	//@Test
	void testRepository() {
		ProductEntity productEntity = ProductEntity.builder()
				.sku("nestle234")
				.price(BigDecimal.valueOf(123.45))
				.title("Nestle Chocolate")
				.quantity(12)
				.build();

		ProductEntity product = productRepository.save(productEntity);
		System.out.println(product);
	}

	//@Test
	void getProductRepository(){
		List<ProductEntity> entities = productRepository.findAll();
		System.out.println(entities);
	}

//	@Test
	void findAllProductsByPriceDesc(){
		productRepository.findAllProductsByOrderByPriceDesc()
				.forEach(System.out::println);
	}
}
