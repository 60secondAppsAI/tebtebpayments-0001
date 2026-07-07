package com.tebtebpayments.dao;

import java.util.List;
import java.util.Date;

import com.tebtebpayments.dao.GenericDAO;
import com.tebtebpayments.domain.Feedback;




import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface FeedbackDAO extends GenericDAO<Feedback, Integer> {
  
	List<Feedback> findAll();
	


}

