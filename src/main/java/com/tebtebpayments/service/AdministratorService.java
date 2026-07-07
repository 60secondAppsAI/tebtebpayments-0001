package com.tebtebpayments.service;

import java.util.List;
import java.util.Date;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.tebtebpayments.domain.Administrator;
import com.tebtebpayments.dto.AdministratorDTO;
import com.tebtebpayments.dto.AdministratorSearchDTO;
import com.tebtebpayments.dto.AdministratorPageDTO;
import com.tebtebpayments.dto.AdministratorConvertCriteriaDTO;
import com.tebtebpayments.service.GenericService;
import com.tebtebpayments.dto.common.RequestDTO;
import com.tebtebpayments.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface AdministratorService extends GenericService<Administrator, Integer> {

	List<Administrator> findAll();

	ResultDTO addAdministrator(AdministratorDTO administratorDTO, RequestDTO requestDTO);

	ResultDTO updateAdministrator(AdministratorDTO administratorDTO, RequestDTO requestDTO);

    Page<Administrator> getAllAdministrators(Pageable pageable);

    Page<Administrator> getAllAdministrators(Specification<Administrator> spec, Pageable pageable);

	ResponseEntity<AdministratorPageDTO> getAdministrators(AdministratorSearchDTO administratorSearchDTO);
	
	List<AdministratorDTO> convertAdministratorsToAdministratorDTOs(List<Administrator> administrators, AdministratorConvertCriteriaDTO convertCriteria);

	AdministratorDTO getAdministratorDTOById(Integer administratorId);



	
}
