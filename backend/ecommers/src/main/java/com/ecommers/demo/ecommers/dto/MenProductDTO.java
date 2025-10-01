package com.ecommers.demo.ecommers.dto;

import java.util.List;

public class MenProductDTO {
	private Long id;
    private String brand;
    private String type;
    private List<String> size;
    private double price;
    private int quantity;
    private List<String> color;

    public String getBrand() {
        return brand;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public List<String> getSize() {
        return size;
    }
    public void setSize(List<String> size) {
        this.size = size;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<String> getColor() {
        return color;
    }
    public void setColor(List<String> color) {
        this.color = color;
    }

   

    public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Override
	public String toString() {
		return "MenProductDTO [id=" + id + ", brand=" + brand + ", type=" + type + ", size=" + size + ", price=" + price
				+ ", quantity=" + quantity + ", color=" + color + "]";
	}
	

    public MenProductDTO(Long id, String brand, String type, List<String> size, double price, int quantity,
			List<String> color) {
		super();
		this.id = id;
		this.brand = brand;
		this.type = type;
		this.size = size;
		this.price = price;
		this.quantity = quantity;
		this.color = color;
	}
	public MenProductDTO() {}
}
