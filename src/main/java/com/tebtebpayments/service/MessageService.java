package com.tebtebpayments.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebpayments.domain.Message;
import com.tebtebpayments.dto.MessageDTO;
import com.tebtebpayments.dto.MessageSearchDTO;
import com.tebtebpayments.dto.MessagePageDTO;
import com.tebtebpayments.dto.MessageConvertCriteriaDTO;
import com.tebtebpayments.service.GenericService;
import com.tebtebpayments.dto.common.RequestDTO;
import com.tebtebpayments.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MessageService extends GenericService<Message, Integer> {

	List<Message> findAll();

	ResultDTO addMessage(MessageDTO messageDTO, RequestDTO requestDTO);

	ResultDTO updateMessage(MessageDTO messageDTO, RequestDTO requestDTO);

    Page<Message> getAllMessages(Pageable pageable);

    Page<Message> getAllMessages(Specification<Message> spec, Pageable pageable);

	ResponseEntity<MessagePageDTO> getMessages(MessageSearchDTO messageSearchDTO);
	
	List<MessageDTO> convertMessagesToMessageDTOs(List<Message> messages, MessageConvertCriteriaDTO convertCriteria);

	MessageDTO getMessageDTOById(Integer messageId);



	
}
