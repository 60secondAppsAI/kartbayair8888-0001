package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.UserPreference;
import com.kartbayair8888.dto.UserPreferenceDTO;
import com.kartbayair8888.dto.UserPreferenceSearchDTO;
import com.kartbayair8888.dto.UserPreferencePageDTO;
import com.kartbayair8888.dto.UserPreferenceConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface UserPreferenceService extends GenericService<UserPreference, Integer> {

	List<UserPreference> findAll();

	ResultDTO addUserPreference(UserPreferenceDTO userPreferenceDTO, RequestDTO requestDTO);

	ResultDTO updateUserPreference(UserPreferenceDTO userPreferenceDTO, RequestDTO requestDTO);

    Page<UserPreference> getAllUserPreferences(Pageable pageable);

    Page<UserPreference> getAllUserPreferences(Specification<UserPreference> spec, Pageable pageable);

	ResponseEntity<UserPreferencePageDTO> getUserPreferences(UserPreferenceSearchDTO userPreferenceSearchDTO);
	
	List<UserPreferenceDTO> convertUserPreferencesToUserPreferenceDTOs(List<UserPreference> userPreferences, UserPreferenceConvertCriteriaDTO convertCriteria);

	UserPreferenceDTO getUserPreferenceDTOById(Integer userPreferenceId);







}





