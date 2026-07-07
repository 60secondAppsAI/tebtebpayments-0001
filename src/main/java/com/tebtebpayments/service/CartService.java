package com.tebtebpayments.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebpayments.domain.Cart;
import com.tebtebpayments.dto.CartDTO;
import com.tebtebpayments.dto.CartSearchDTO;
import com.tebtebpayments.dto.CartPageDTO;
import com.tebtebpayments.dto.CartConvertCriteriaDTO;
import com.tebtebpayments.service.GenericService;
import com.tebtebpayments.dto.common.RequestDTO;
import com.tebtebpayments.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CartService extends GenericService<Cart, Integer> {

	List<Cart> findAll();

	ResultDTO addCart(CartDTO cartDTO, RequestDTO requestDTO);

	ResultDTO updateCart(CartDTO cartDTO, RequestDTO requestDTO);

    Page<Cart> getAllCarts(Pageable pageable);

    Page<Cart> getAllCarts(Specification<Cart> spec, Pageable pageable);

	ResponseEntity<CartPageDTO> getCarts(CartSearchDTO cartSearchDTO);
	
	List<CartDTO> convertCartsToCartDTOs(List<Cart> carts, CartConvertCriteriaDTO convertCriteria);

	CartDTO getCartDTOById(Integer cartId);



	
}
