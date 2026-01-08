package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.CleaningFee;
import com.kartbayair8888.dto.CleaningFeeDTO;
import com.kartbayair8888.dto.CleaningFeeSearchDTO;
import com.kartbayair8888.dto.CleaningFeePageDTO;
import com.kartbayair8888.dto.CleaningFeeConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CleaningFeeService extends GenericService<CleaningFee, Integer> {

	List<CleaningFee> findAll();

	ResultDTO addCleaningFee(CleaningFeeDTO cleaningFeeDTO, RequestDTO requestDTO);

	ResultDTO updateCleaningFee(CleaningFeeDTO cleaningFeeDTO, RequestDTO requestDTO);

    Page<CleaningFee> getAllCleaningFees(Pageable pageable);

    Page<CleaningFee> getAllCleaningFees(Specification<CleaningFee> spec, Pageable pageable);

	ResponseEntity<CleaningFeePageDTO> getCleaningFees(CleaningFeeSearchDTO cleaningFeeSearchDTO);
	
	List<CleaningFeeDTO> convertCleaningFeesToCleaningFeeDTOs(List<CleaningFee> cleaningFees, CleaningFeeConvertCriteriaDTO convertCriteria);

	CleaningFeeDTO getCleaningFeeDTOById(Integer cleaningFeeId);







}





