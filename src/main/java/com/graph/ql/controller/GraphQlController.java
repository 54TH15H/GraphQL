package com.graph.ql.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.graph.ql.dto.Product;
import com.graph.ql.dto.ProductInput;
import com.graph.ql.dto.UpdateInput;
import com.graph.ql.exception.ProductNotFoundException;

@Controller
public class GraphQlController {

	private final List<Product> products = new ArrayList<>();

	public GraphQlController() {
		products.add(new Product(1, "one", "desc one"));
		products.add(new Product(2, "two", "desc two"));
		products.add(new Product(3, "three", "desc three"));
	}

	@QueryMapping
	public List<Product> getProducts() {
		return products;
	}

	@QueryMapping
	public Product getProduct(@Argument int id) throws ProductNotFoundException {
		return products.stream().filter(p -> p.getId() == id).findFirst()
				.orElseThrow(() -> new ProductNotFoundException("Product with id " + id + " not found"));
	}

	@MutationMapping
	public Product addProduct(@Argument ProductInput input) {
		int newId = products.isEmpty() ? 1 : products.get(products.size() - 1).getId() + 1;

		Product product = new Product(newId, input.getName(), input.getDescription());
		products.add(product);
		
//		Collections.sort(products, (a, b) -> (a.getId() - b.getId()));

		return product;
	}

	@MutationMapping
	public Product updateProduct(@Argument UpdateInput input) throws ProductNotFoundException {

		Product existing = products.stream().filter(p -> p.getId() == input.getId()).findFirst()
				.orElseThrow(() -> new ProductNotFoundException("Product with id " + input.getId() + " not found"));

		if (input.getNewProduct().getName() != null) {
			existing.setName(input.getNewProduct().getName());
		}
		if (input.getNewProduct().getDescription() != null) {
			existing.setDescription(input.getNewProduct().getDescription());
		}

		return existing;
	}

	@MutationMapping
	public Product deleteProduct(@Argument int id) throws ProductNotFoundException {

		Product product = products.stream().filter(p -> p.getId() == id).findFirst()
				.orElseThrow(() -> new ProductNotFoundException("Product with id " + id + " not found"));

		products.remove(product);
		return product;
	}
}
