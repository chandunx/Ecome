package com.ecommers.demo.ecommers.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommers.demo.ecommers.entity.CartItem;
import com.ecommers.demo.ecommers.repository.CartItemDeleteRepository;
import com.ecommers.demo.ecommers.repository.CartItemRepository;
@Service
public class CartService {
	
	    @Autowired
	    private CartItemRepository cartRepo;
	    @Autowired
	    private CartItemDeleteRepository deletCartRepo;
	
	 
	    public CartItem addToCart(CartItem item) {
	        return cartRepo.save(item);
	    }
	
	   
	    public List<CartItem> getCartByUserId(String userId) {
	        return cartRepo.findByUserId(userId);
	    }
	
	  
	    public void removeFromCart(String userId, Long productId) {
	        cartRepo.deleteByUserIdAndProductId(userId, productId);
	    }

	
	    public CartItem updateQuantity(String id, int quantity) {
	        CartItem item = cartRepo.findById(id)
	                .orElseThrow(() -> new RuntimeException("Item not found"));
	        item.setQuantity(quantity);
	        return cartRepo.save(item);
	    }
}

