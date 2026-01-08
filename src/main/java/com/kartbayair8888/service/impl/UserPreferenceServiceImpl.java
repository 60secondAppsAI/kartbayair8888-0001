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
import com.kartbayair8888.dao.UserPreferenceDAO;
import com.kartbayair8888.domain.UserPreference;
import com.kartbayair8888.dto.UserPreferenceDTO;
import com.kartbayair8888.dto.UserPreferenceSearchDTO;
import com.kartbayair8888.dto.UserPreferencePageDTO;
import com.kartbayair8888.dto.UserPreferenceConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.UserPreferenceService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class UserPreferenceServiceImpl extends GenericServiceImpl<UserPreference, Integer> implements UserPreferenceService {

    private final static Logger logger = LoggerFactory.getLogger(UserPreferenceServiceImpl.class);

	@Autowired
	UserPreferenceDAO userPreferenceDao;

	


	@Override
	public GenericDAO<UserPreference, Integer> getDAO() {
		return (GenericDAO<UserPreference, Integer>) userPreferenceDao;
	}
	
	public List<UserPreference> findAll () {
		List<UserPreference> userPreferences = userPreferenceDao.findAll();
		
		return userPreferences;	
		
	}

	public ResultDTO addUserPreference(UserPreferenceDTO userPreferenceDTO, RequestDTO requestDTO) {

		UserPreference userPreference = new UserPreference();

		userPreference.setUserPreferenceId(userPreferenceDTO.getUserPreferenceId());


		userPreference.setPreference(userPreferenceDTO.getPreference());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		userPreference = userPreferenceDao.save(userPreference);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<UserPreference> getAllUserPreferences(Pageable pageable) {
		return userPreferenceDao.findAll(pageable);
	}

	public Page<UserPreference> getAllUserPreferences(Specification<UserPreference> spec, Pageable pageable) {
		return userPreferenceDao.findAll(spec, pageable);
	}

	public ResponseEntity<UserPreferencePageDTO> getUserPreferences(UserPreferenceSearchDTO userPreferenceSearchDTO) {
	
			Integer userPreferenceId = userPreferenceSearchDTO.getUserPreferenceId(); 
 			String preference = userPreferenceSearchDTO.getPreference(); 
 			String sortBy = userPreferenceSearchDTO.getSortBy();
			String sortOrder = userPreferenceSearchDTO.getSortOrder();
			String searchQuery = userPreferenceSearchDTO.getSearchQuery();
			Integer page = userPreferenceSearchDTO.getPage();
			Integer size = userPreferenceSearchDTO.getSize();

	        Specification<UserPreference> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, userPreferenceId, "userPreferenceId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, preference, "preference"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("preference")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<UserPreference> userPreferences = this.getAllUserPreferences(spec, pageable);
		
		//System.out.println(String.valueOf(userPreferences.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(userPreferences.getTotalPages()));
		
		List<UserPreference> userPreferencesList = userPreferences.getContent();
		
		UserPreferenceConvertCriteriaDTO convertCriteria = new UserPreferenceConvertCriteriaDTO();
		List<UserPreferenceDTO> userPreferenceDTOs = this.convertUserPreferencesToUserPreferenceDTOs(userPreferencesList,convertCriteria);
		
		UserPreferencePageDTO userPreferencePageDTO = new UserPreferencePageDTO();
		userPreferencePageDTO.setUserPreferences(userPreferenceDTOs);
		userPreferencePageDTO.setTotalElements(userPreferences.getTotalElements());
		return ResponseEntity.ok(userPreferencePageDTO);
	}

	public List<UserPreferenceDTO> convertUserPreferencesToUserPreferenceDTOs(List<UserPreference> userPreferences, UserPreferenceConvertCriteriaDTO convertCriteria) {
		
		List<UserPreferenceDTO> userPreferenceDTOs = new ArrayList<UserPreferenceDTO>();
		
		for (UserPreference userPreference : userPreferences) {
			userPreferenceDTOs.add(convertUserPreferenceToUserPreferenceDTO(userPreference,convertCriteria));
		}
		
		return userPreferenceDTOs;

	}
	
	public UserPreferenceDTO convertUserPreferenceToUserPreferenceDTO(UserPreference userPreference, UserPreferenceConvertCriteriaDTO convertCriteria) {
		
		UserPreferenceDTO userPreferenceDTO = new UserPreferenceDTO();
		
		userPreferenceDTO.setUserPreferenceId(userPreference.getUserPreferenceId());

	
		userPreferenceDTO.setPreference(userPreference.getPreference());

	

		
		return userPreferenceDTO;
	}

	public ResultDTO updateUserPreference(UserPreferenceDTO userPreferenceDTO, RequestDTO requestDTO) {
		
		UserPreference userPreference = userPreferenceDao.getById(userPreferenceDTO.getUserPreferenceId());

		userPreference.setUserPreferenceId(ControllerUtils.setValue(userPreference.getUserPreferenceId(), userPreferenceDTO.getUserPreferenceId()));

		userPreference.setPreference(ControllerUtils.setValue(userPreference.getPreference(), userPreferenceDTO.getPreference()));



        userPreference = userPreferenceDao.save(userPreference);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public UserPreferenceDTO getUserPreferenceDTOById(Integer userPreferenceId) {
	
		UserPreference userPreference = userPreferenceDao.getById(userPreferenceId);
			
		
		UserPreferenceConvertCriteriaDTO convertCriteria = new UserPreferenceConvertCriteriaDTO();
		return(this.convertUserPreferenceToUserPreferenceDTO(userPreference,convertCriteria));
	}







}
