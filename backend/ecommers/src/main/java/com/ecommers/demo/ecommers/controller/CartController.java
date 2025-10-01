package com.ecommers.demo.ecommers.controller;


import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommers.demo.ecommers.entity.CartItem;
import com.ecommers.demo.ecommers.service.CartService;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    @Autowired
    private CartService cartService;

    
    @PostMapping("/add")
    public CartItem addItem(@RequestBody CartItem item) {
    	
    	System.out.println("----------"+item);
        return cartService.addToCart(item);
    }

   
    @GetMapping("/{userId}")
    public List<CartItem> getCart(@PathVariable String userId) {
        return cartService.getCartByUserId(userId);
    }

   
    @DeleteMapping("/remove/{userId}/{productId}")
    public String removeItem(@PathVariable String userId, @PathVariable Long productId) {
        cartService.removeFromCart(userId, productId);
        return "Cart item deleted for user: " + userId + " and product: " + productId;
    }

    
    @PutMapping("/update/{id}")
    public com.ecommers.demo.ecommers.entity.CartItem updateQuantity(@PathVariable String id, @RequestParam int quantity) {
        return cartService.updateQuantity(id, quantity);
    }
    
}
