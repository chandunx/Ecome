package com.ecommers.demo.ecommers.dto;

import java.util.List;

public class MobileDTO {
	private long id;
    private String brand;
    private String model;
    private List<String> features;
    private double price;
    private int stock;
    private List<String> colors;
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public List<String> getFeatures() {
		return features;
	}
	public void setFeatures(List<String> features) {
		this.features = features;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getStock() {
		return stock;
	}
	public void setStock(int stock) {
		this.stock = stock;
	}
	public List<String> getColors() {
		return colors;
	}
	public void setColors(List<String> colors) {
		this.colors = colors;
	}


    public MobileDTO(long id, String brand, String model, List<String> features, double price, int stock,
			List<String> colors) {
		super();
		this.id = id;
		this.brand = brand;
		this.model = model;
		this.features = features;
		this.price = price;
		this.stock = stock;
		this.colors = colors;
	}
	@Override
	public String toString() {
		return "MobileDTO [id=" + id + ", brand=" + brand + ", model=" + model + ", features=" + features + ", price="
				+ price + ", stock=" + stock + ", colors=" + colors + "]";
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public MobileDTO() {}
}