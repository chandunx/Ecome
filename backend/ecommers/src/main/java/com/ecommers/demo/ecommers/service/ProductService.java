package com.ecommers.demo.ecommers.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommers.demo.ecommers.dto.IdGenerator;
import com.ecommers.demo.ecommers.dto.MenProductDTO;
import com.ecommers.demo.ecommers.dto.MenProductResponseDTO;
import com.ecommers.demo.ecommers.dto.MenProductsDTO;
import com.ecommers.demo.ecommers.dto.MobileDTO;
import com.ecommers.demo.ecommers.dto.MobileResponseDTO;
import com.ecommers.demo.ecommers.dto.WomenProductDTO;
import com.ecommers.demo.ecommers.dto.WomenProductResponseDTO;
import com.ecommers.demo.ecommers.dto.WomenProductsDTO;
import com.ecommers.demo.ecommers.entity.Product;
import com.ecommers.demo.ecommers.entity.User;
import com.ecommers.demo.ecommers.repository.ProductRepository;
import com.ecommers.demo.ecommers.repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    @Autowired
    private  UserRepository userRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProductsByCategoryId(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
    
 

    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
         userRepository.save(user);
         return  user;
    }
    
    public Optional<User> getUserSinged(Long id) {
    	return userRepository.findById(id);
    }
   public User getSignupUserDetails(String username) {
	   return userRepository.findByUserIdSingDetails(username);
   }
    public MenProductResponseDTO getMenProducts() {
        // Sample product 1
    	MenProductDTO product1 = new MenProductDTO();
    	product1.setId(IdGenerator.generateId());
    	product1.setBrand("Puma");
    	product1.setType("tracpaint");
    	product1.setSize(List.of("xl", "x", "xxl"));
    	product1.setPrice(100);
    	product1.setQuantity(10);
    	product1.setColor(List.of("red", "green"));

    	MenProductDTO product2 = new MenProductDTO();
    	product2.setId(IdGenerator.generateId());
    	product2.setBrand("TracPaint");
    	product2.setType("jeans");
    	product2.setSize(List.of("xl", "x", "xxl", "xx"));
    	product2.setPrice(1000);
    	product2.setQuantity(20);
    	product2.setColor(List.of("red", "green", "yellow"));

    	MenProductDTO product3 = new MenProductDTO();
    	product3.setId(IdGenerator.generateId());
    	product3.setBrand("Apple");
    	product3.setType("tracpaintModel1");
    	product3.setSize(List.of("xl", "x", "xxl"));
    	product3.setPrice(100);
    	product3.setQuantity(10);
    	product3.setColor(List.of("blue", "orange"));

    	MenProductDTO product4 = new MenProductDTO();
    	product4.setId(IdGenerator.generateId());
    	product4.setBrand("Reebok");
    	product4.setType("sneakers");
    	product4.setSize(List.of("s", "m", "l"));
    	product4.setPrice(120);
    	product4.setQuantity(8);
    	product4.setColor(List.of("white", "grey"));

    	MenProductDTO product5 = new MenProductDTO();
    	product5.setId(IdGenerator.generateId());
    	product5.setBrand("Adidas");
    	product5.setType("trackSuit");
    	product5.setSize(List.of("m", "l", "xl"));
    	product5.setPrice(800);
    	product5.setQuantity(12);
    	product5.setColor(List.of("black", "red"));

    	MenProductDTO product6 = new MenProductDTO();
    	product6.setId(IdGenerator.generateId());
    	product6.setBrand("Nike");
    	product6.setType("runningShoes");
    	product6.setSize(List.of("m", "l", "xl"));
    	product6.setPrice(150);
    	product6.setQuantity(15);
    	product6.setColor(List.of("black", "white"));

    	MenProductsDTO menProducts = new MenProductsDTO();
    	menProducts.setTractPats(List.of(product1, product4,product3,product5));  
    	menProducts.setMensJeens(List.of(product2,product4,product1));         
    	menProducts.setMensCargo(List.of(product2,product3));           

        MenProductResponseDTO response = new MenProductResponseDTO();
        response.setMenProducts(menProducts);

        return response;
    }
    
    public WomenProductResponseDTO getWomenProducts() {
    	WomenProductDTO p1 = new WomenProductDTO();
    	p1.setId(IdGenerator.generateId());
    	p1.setPrice(1200);
    	p1.setBrand("Biba");
    	p1.setType("kurti");
    	p1.setSize(List.of("S", "M", "L", "XL"));
    	p1.setQuantity(15);
    	p1.setColor(List.of("red", "blue"));

    	WomenProductDTO p2 = new WomenProductDTO();
    	p2.setId(IdGenerator.generateId());
    	p2.setPrice(2500);
    	p2.setBrand("Raymond");
    	p2.setType("saree");
    	p2.setSize(List.of("free size"));
    	p2.setQuantity(7);
    	p2.setColor(List.of("green", "gold"));

    	WomenProductDTO p3 = new WomenProductDTO();
    	p3.setId(IdGenerator.generateId());
    	p3.setPrice(1800);
    	p3.setBrand("FabIndia");
    	p3.setType("lehenga");
    	p3.setSize(List.of("M", "L"));
    	p3.setQuantity(10);
    	p3.setColor(List.of("pink", "white"));

    	WomenProductDTO p4 = new WomenProductDTO();
    	p4.setId(IdGenerator.generateId());
    	p4.setPrice(1500);
    	p4.setBrand("W");
    	p4.setType("tunic");
    	p4.setSize(List.of("S", "M"));
    	p4.setQuantity(12);
    	p4.setColor(List.of("orange", "brown"));

    	WomenProductDTO p5 = new WomenProductDTO();
    	p5.setId(IdGenerator.generateId());
    	p5.setPrice(2200);
    	p5.setBrand("Global Desi");
    	p5.setType("maxi dress");
    	p5.setSize(List.of("L", "XL"));
    	p5.setQuantity(9);
    	p5.setColor(List.of("purple", "black"));

    	WomenProductDTO p6 = new WomenProductDTO();
    	p6.setId(IdGenerator.generateId());
    	p6.setPrice(2700);
    	p6.setBrand("Aurelia");
    	p6.setType("palazzo");
    	p6.setSize(List.of("M", "L", "XL"));
    	p6.setQuantity(8);
    	p6.setColor(List.of("yellow", "green"));

        WomenProductsDTO womenProducts = new WomenProductsDTO();
        womenProducts.setKurtis(List.of(p1,p2,p4,p6));
        womenProducts.setSarees(List.of(p4,p2));
        womenProducts.setTops(List.of(p1,p2,p6)); 

        WomenProductResponseDTO response = new WomenProductResponseDTO();
        response.setWomenProducts(womenProducts);
        return response;
    }
    
    
    public MobileResponseDTO getMobileProducts() {
    	MobileDTO m1 = new MobileDTO();
    	m1.setId(IdGenerator.generateId());
    	m1.setBrand("Samsung");
    	m1.setModel("Galaxy S23");
    	m1.setFeatures(List.of("5G", "128GB", "AMOLED"));
    	m1.setPrice(69999);
    	m1.setStock(10);
    	m1.setColors(List.of("black", "silver"));

    	MobileDTO m2 = new MobileDTO();
    	m2.setId(IdGenerator.generateId());
    	m2.setBrand("Apple");
    	m2.setModel("iPhone 15");
    	m2.setFeatures(List.of("iOS", "256GB", "Retina"));
    	m2.setPrice(99999);
    	m2.setStock(5);
    	m2.setColors(List.of("blue", "pink"));

    	MobileDTO m3 = new MobileDTO();
    	m3.setId(IdGenerator.generateId());
    	m3.setBrand("OnePlus");
    	m3.setModel("OnePlus 13");
    	m3.setFeatures(List.of("OxygenOS", "256GB", "Fluid AMOLED"));
    	m3.setPrice(55999);
    	m3.setStock(7);
    	m3.setColors(List.of("red", "black"));

    	MobileDTO m4 = new MobileDTO();
    	m4.setId(IdGenerator.generateId());
    	m4.setBrand("Xiaomi");
    	m4.setModel("Xiaomi 15 Ultra");
    	m4.setFeatures(List.of("MIUI", "512GB", "HDR Display"));
    	m4.setPrice(64999);
    	m4.setStock(8);
    	m4.setColors(List.of("white", "gray"));

    	MobileDTO m5 = new MobileDTO();
    	m5.setId(IdGenerator.generateId());
    	m5.setBrand("Realme");
    	m5.setModel("Realme GT 7");
    	m5.setFeatures(List.of("120W Fast Charge", "256GB", "AMOLED"));
    	m5.setPrice(34999);
    	m5.setStock(15);
    	m5.setColors(List.of("yellow", "blue"));

    	MobileDTO m6 = new MobileDTO();
    	m6.setId(IdGenerator.generateId());
    	m6.setBrand("Motorola");
    	m6.setModel("Edge 60 Pro");
    	m6.setFeatures(List.of("Stock Android", "256GB", "OLED"));
    	m6.setPrice(39999);
    	m6.setStock(9);
    	m6.setColors(List.of("black", "silver"));

        MobileResponseDTO response = new MobileResponseDTO();
        response.setMobiles(List.of(m1, m2,m3,m4,m6,m5));
        return response;
    }
    
    
}
