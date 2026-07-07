package com.tebtebpayments.dto;

import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class BrowseAdministratorDTO {

	private Integer ownerId;

	private Integer administratorId;

	private Integer administratorStatus;
	
	private Integer nextOrPrevious;
}

