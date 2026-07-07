package com.tebtebpayments.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseCartDTO {

	private Integer ownerId;

	private Integer cartId;

	private Integer cartStatus;
	
	private Integer nextOrPrevious;
}

