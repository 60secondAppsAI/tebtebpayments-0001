package com.tebtebpayments.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebpayments.domain.WishList;
import com.tebtebpayments.dto.WishListDTO;
import com.tebtebpayments.dto.WishListSearchDTO;
import com.tebtebpayments.dto.WishListPageDTO;
import com.tebtebpayments.dto.WishListConvertCriteriaDTO;
import com.tebtebpayments.service.GenericService;
import com.tebtebpayments.dto.common.RequestDTO;
import com.tebtebpayments.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface WishListService extends GenericService<WishList, Integer> {

	List<WishList> findAll();

	ResultDTO addWishList(WishListDTO wishListDTO, RequestDTO requestDTO);

	ResultDTO updateWishList(WishListDTO wishListDTO, RequestDTO requestDTO);

    Page<WishList> getAllWishLists(Pageable pageable);

    Page<WishList> getAllWishLists(Specification<WishList> spec, Pageable pageable);

	ResponseEntity<WishListPageDTO> getWishLists(WishListSearchDTO wishListSearchDTO);
	
	List<WishListDTO> convertWishListsToWishListDTOs(List<WishList> wishLists, WishListConvertCriteriaDTO convertCriteria);

	WishListDTO getWishListDTOById(Integer wishListId);



	
}
