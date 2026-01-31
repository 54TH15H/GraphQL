package com.graph.ql.exception;

public class ProductNotFoundException extends Exception{

	private static final long serialVersionUID = 1L;
	
	public String message = "";
	
	public ProductNotFoundException(){
		super();
	}
	
	public ProductNotFoundException(String message){
		super();
		this.message = message;
	}
	
}
