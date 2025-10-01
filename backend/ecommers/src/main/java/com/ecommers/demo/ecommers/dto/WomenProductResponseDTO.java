package com.ecommers.demo.ecommers.dto;
public class WomenProductResponseDTO {
    private WomenProductsDTO womenProducts;

	public WomenProductsDTO getWomenProducts() {
		return womenProducts;
	}

	public void setWomenProducts(WomenProductsDTO womenProducts) {
		this.womenProducts = womenProducts;
	}

	@Override
	public String toString() {
		return "WomenProductResponseDTO [getClass()=" + getClass() + ", hashCode()=" + hashCode() + ", toString()="
				+ super.toString() + "]";
	}

	public WomenProductResponseDTO(WomenProductsDTO womenProducts) {
		super();
		this.womenProducts = womenProducts;
	}
    
public WomenProductResponseDTO() {}
   }