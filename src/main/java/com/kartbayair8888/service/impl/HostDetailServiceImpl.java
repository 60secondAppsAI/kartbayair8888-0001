package com.kartbayair8888.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.service.impl.GenericServiceImpl;
import com.kartbayair8888.dao.HostDetailDAO;
import com.kartbayair8888.domain.HostDetail;
import com.kartbayair8888.dto.HostDetailDTO;
import com.kartbayair8888.dto.HostDetailSearchDTO;
import com.kartbayair8888.dto.HostDetailPageDTO;
import com.kartbayair8888.dto.HostDetailConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.HostDetailService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class HostDetailServiceImpl extends GenericServiceImpl<HostDetail, Integer> implements HostDetailService {

    private final static Logger logger = LoggerFactory.getLogger(HostDetailServiceImpl.class);

	@Autowired
	HostDetailDAO hostDetailDao;

	


	@Override
	public GenericDAO<HostDetail, Integer> getDAO() {
		return (GenericDAO<HostDetail, Integer>) hostDetailDao;
	}
	
	public List<HostDetail> findAll () {
		List<HostDetail> hostDetails = hostDetailDao.findAll();
		
		return hostDetails;	
		
	}

	public ResultDTO addHostDetail(HostDetailDTO hostDetailDTO, RequestDTO requestDTO) {

		HostDetail hostDetail = new HostDetail();

		hostDetail.setHostDetailId(hostDetailDTO.getHostDetailId());


		hostDetail.setBiography(hostDetailDTO.getBiography());


		hostDetail.setProfilePicture(hostDetailDTO.getProfilePicture());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		hostDetail = hostDetailDao.save(hostDetail);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<HostDetail> getAllHostDetails(Pageable pageable) {
		return hostDetailDao.findAll(pageable);
	}

	public Page<HostDetail> getAllHostDetails(Specification<HostDetail> spec, Pageable pageable) {
		return hostDetailDao.findAll(spec, pageable);
	}

	public ResponseEntity<HostDetailPageDTO> getHostDetails(HostDetailSearchDTO hostDetailSearchDTO) {
	
			Integer hostDetailId = hostDetailSearchDTO.getHostDetailId(); 
 			String biography = hostDetailSearchDTO.getBiography(); 
 			String profilePicture = hostDetailSearchDTO.getProfilePicture(); 
 			String sortBy = hostDetailSearchDTO.getSortBy();
			String sortOrder = hostDetailSearchDTO.getSortOrder();
			String searchQuery = hostDetailSearchDTO.getSearchQuery();
			Integer page = hostDetailSearchDTO.getPage();
			Integer size = hostDetailSearchDTO.getSize();

	        Specification<HostDetail> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, hostDetailId, "hostDetailId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, biography, "biography"); 
			
			spec = ControllerUtils.andIfNecessary(spec, profilePicture, "profilePicture"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("biography")), "%" + searchQuery.toLowerCase() + "%") 
             , cb.like(cb.lower(root.get("profilePicture")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<HostDetail> hostDetails = this.getAllHostDetails(spec, pageable);
		
		//System.out.println(String.valueOf(hostDetails.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(hostDetails.getTotalPages()));
		
		List<HostDetail> hostDetailsList = hostDetails.getContent();
		
		HostDetailConvertCriteriaDTO convertCriteria = new HostDetailConvertCriteriaDTO();
		List<HostDetailDTO> hostDetailDTOs = this.convertHostDetailsToHostDetailDTOs(hostDetailsList,convertCriteria);
		
		HostDetailPageDTO hostDetailPageDTO = new HostDetailPageDTO();
		hostDetailPageDTO.setHostDetails(hostDetailDTOs);
		hostDetailPageDTO.setTotalElements(hostDetails.getTotalElements());
		return ResponseEntity.ok(hostDetailPageDTO);
	}

	public List<HostDetailDTO> convertHostDetailsToHostDetailDTOs(List<HostDetail> hostDetails, HostDetailConvertCriteriaDTO convertCriteria) {
		
		List<HostDetailDTO> hostDetailDTOs = new ArrayList<HostDetailDTO>();
		
		for (HostDetail hostDetail : hostDetails) {
			hostDetailDTOs.add(convertHostDetailToHostDetailDTO(hostDetail,convertCriteria));
		}
		
		return hostDetailDTOs;

	}
	
	public HostDetailDTO convertHostDetailToHostDetailDTO(HostDetail hostDetail, HostDetailConvertCriteriaDTO convertCriteria) {
		
		HostDetailDTO hostDetailDTO = new HostDetailDTO();
		
		hostDetailDTO.setHostDetailId(hostDetail.getHostDetailId());

	
		hostDetailDTO.setBiography(hostDetail.getBiography());

	
		hostDetailDTO.setProfilePicture(hostDetail.getProfilePicture());

	

		
		return hostDetailDTO;
	}

	public ResultDTO updateHostDetail(HostDetailDTO hostDetailDTO, RequestDTO requestDTO) {
		
		HostDetail hostDetail = hostDetailDao.getById(hostDetailDTO.getHostDetailId());

		hostDetail.setHostDetailId(ControllerUtils.setValue(hostDetail.getHostDetailId(), hostDetailDTO.getHostDetailId()));

		hostDetail.setBiography(ControllerUtils.setValue(hostDetail.getBiography(), hostDetailDTO.getBiography()));

		hostDetail.setProfilePicture(ControllerUtils.setValue(hostDetail.getProfilePicture(), hostDetailDTO.getProfilePicture()));



        hostDetail = hostDetailDao.save(hostDetail);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public HostDetailDTO getHostDetailDTOById(Integer hostDetailId) {
	
		HostDetail hostDetail = hostDetailDao.getById(hostDetailId);
			
		
		HostDetailConvertCriteriaDTO convertCriteria = new HostDetailConvertCriteriaDTO();
		return(this.convertHostDetailToHostDetailDTO(hostDetail,convertCriteria));
	}







}
