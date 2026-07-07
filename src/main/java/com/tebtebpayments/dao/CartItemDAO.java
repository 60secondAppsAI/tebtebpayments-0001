package com.tebtebpayments.dao;

import java.util.List;
import java.util.Date;

import com.tebtebpayments.dao.GenericDAO;
import com.tebtebpayments.domain.CartItem;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface CartItemDAO extends GenericDAO<CartItem, Integer> {
  
	List<CartItem> findAll();
	


}

