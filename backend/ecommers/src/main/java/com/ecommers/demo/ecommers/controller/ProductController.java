package com.ecommers.demo.ecommers.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ecommers.demo.ecommers.dto.MenProductResponseDTO;
import com.ecommers.demo.ecommers.dto.MobileResponseDTO;
import com.ecommers.demo.ecommers.dto.WomenProductResponseDTO;
import com.ecommers.demo.ecommers.entity.LoginRequest;
import com.ecommers.demo.ecommers.entity.LoginResponse;
import com.ecommers.demo.ecommers.entity.Product;
import com.ecommers.demo.ecommers.entity.User;
import com.ecommers.demo.ecommers.repository.ProductRepository;
import com.ecommers.demo.ecommers.service.AuthServiceLoginservice;
import com.ecommers.demo.ecommers.service.ProductService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
   
    private final  AuthServiceLoginservice authServiceLoginservice;
    
    public ProductController(ProductService productService,AuthServiceLoginservice authServiceLoginservice) {
        this.productService = productService;
        this.authServiceLoginservice=authServiceLoginservice;
    }

    @GetMapping("/category/{id}")//sample for code
    public List<Product> getProductsByCategory(@PathVariable Long id) {
    	return productService.getProductsByCategoryId(id);
    }
    
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        try {
        	User savedUser = productService.registerUser(user);
        	return ResponseEntity.ok(savedUser);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                 .body("Error during signup: " + e.getMessage());
        }
    }
    @GetMapping("/profile/{id}")
    public Optional<User> getUserSinged(@PathVariable Long id) {
    	return productService.getUserSinged(id);
    }
    @GetMapping("/{username}")
    public User getSignupDetails(@PathVariable String username) {
    	return productService.getSignupUserDetails(username);
    }
    
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
    	LoginResponse resp=authServiceLoginservice.login(request);
    	if( resp!=null) {
    	  resp.getStatus().equals("success");
    	  resp.setUserId(request.getUsername());
    	}
        return resp;
    }
    
    @GetMapping("/men")
    public MenProductResponseDTO getMenProducts() {
        return productService.getMenProducts();
    }

    @GetMapping("/mobiles")
    public MobileResponseDTO getMobileProducts1() {
        return productService.getMobileProducts();
    }

    @GetMapping("/women")
    public WomenProductResponseDTO getWomenProducts() {
        return productService.getWomenProducts();
    }
    
}
