package com.tebtebpayments.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseWishListDTO {

	private Integer ownerId;

	private Integer wishListId;

	private Integer wishListStatus;
	
	private Integer nextOrPrevious;
}

