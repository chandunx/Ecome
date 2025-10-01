package com.ecommers.demo.ecommers.dto;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table
public class CartItemDelete {
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String userId;     
	    private Long productId;  
	    private int quantity;
	    private String brand;
	    private String color;
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getUserId() {
			return userId;
		}
		public void setUserId(String userId) {
			this.userId = userId;
		}
		public Long getProductId() {
			return productId;
		}
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public String getColor() {
			return color;
		}
		public void setColor(String color) {
			this.color = color;
		}
		public void setProductId(Long productId) {
			this.productId = productId;
		}
		public int getQuantity() {
			return quantity;
		}
		public void setQuantity(int quantity) {
			this.quantity = quantity;
		}
		
	    
	   
		@Override
		public String toString() {
			return "CartItemDelete [id=" + id + ", userId=" + userId + ", productId=" + productId + ", quantity="
					+ quantity + ", brand=" + brand + ", color=" + color + "]";
		}
		
		public CartItemDelete(Long id, String userId, Long productId, int quantity, String brand, String color) {
			super();
			this.id = id;
			this.userId = userId;
			this.productId = productId;
			this.quantity = quantity;
			this.brand = brand;
			this.color = color;
		}
		public CartItemDelete() {}
	
}

