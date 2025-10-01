package com.ecommers.demo.ecommers.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommers.demo.ecommers.dto.CartItemDelete;
import com.ecommers.demo.ecommers.entity.CartItem;


@Repository
public interface  CartItemDeleteRepository extends JpaRepository<CartItem, String>{
	
//		@Query("DELETE FROM Cart c WHERE c.id = :id")
//	    public void deleteById(@Param("id") Long id);

}

