package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.HostDetail;
import com.kartbayair8888.dto.HostDetailDTO;
import com.kartbayair8888.dto.HostDetailSearchDTO;
import com.kartbayair8888.dto.HostDetailPageDTO;
import com.kartbayair8888.dto.HostDetailConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface HostDetailService extends GenericService<HostDetail, Integer> {

	List<HostDetail> findAll();

	ResultDTO addHostDetail(HostDetailDTO hostDetailDTO, RequestDTO requestDTO);

	ResultDTO updateHostDetail(HostDetailDTO hostDetailDTO, RequestDTO requestDTO);

    Page<HostDetail> getAllHostDetails(Pageable pageable);

    Page<HostDetail> getAllHostDetails(Specification<HostDetail> spec, Pageable pageable);

	ResponseEntity<HostDetailPageDTO> getHostDetails(HostDetailSearchDTO hostDetailSearchDTO);
	
	List<HostDetailDTO> convertHostDetailsToHostDetailDTOs(List<HostDetail> hostDetails, HostDetailConvertCriteriaDTO convertCriteria);

	HostDetailDTO getHostDetailDTOById(Integer hostDetailId);







}





