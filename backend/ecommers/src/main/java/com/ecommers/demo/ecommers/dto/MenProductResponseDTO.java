package com.ecommers.demo.ecommers.dto;

public class MenProductResponseDTO {
    private MenProductsDTO menProducts;

	public MenProductsDTO getMenProducts() {
		return menProducts;
	}

	public void setMenProducts(MenProductsDTO menProducts) {
		this.menProducts = menProducts;
	}

	@Override
	public String toString() {
		return "MenProductResponseDTO [menProducts=" + menProducts + "]";
	}

	public MenProductResponseDTO(MenProductsDTO menProducts) {
		super();
		this.menProducts = menProducts;
	}

   public MenProductResponseDTO() {}
}
