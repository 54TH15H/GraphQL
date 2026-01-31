package com.graph.ql.dto;

public class UpdateInput {
	private int id;
	private ProductInput newProduct;

	public UpdateInput() {

	}

	public UpdateInput(int id, ProductInput newProduct) {
		super();
		this.id = id;
		this.newProduct = newProduct;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public ProductInput getNewProduct() {
		return newProduct;
	}

	public void setNewProduct(ProductInput newProduct) {
		this.newProduct = newProduct;
	}

	@Override
	public String toString() {
		return "UpdateInput [id=" + id + ", newProduct=" + newProduct + "]";
	}

}
