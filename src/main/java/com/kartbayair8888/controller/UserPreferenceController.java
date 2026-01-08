package com.kartbayair8888.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.kartbayair8888.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.kartbayair8888.domain.UserPreference;
import com.kartbayair8888.dto.UserPreferenceDTO;
import com.kartbayair8888.dto.UserPreferenceSearchDTO;
import com.kartbayair8888.dto.UserPreferencePageDTO;
import com.kartbayair8888.service.UserPreferenceService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/userPreference")
@RestController
public class UserPreferenceController {

	private final static Logger logger = LoggerFactory.getLogger(UserPreferenceController.class);

	@Autowired
	UserPreferenceService userPreferenceService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<UserPreference> getAll() {

		List<UserPreference> userPreferences = userPreferenceService.findAll();
		
		return userPreferences;	
	}

	@GetMapping(value = "/{userPreferenceId}")
	@ResponseBody
	public UserPreferenceDTO getUserPreference(@PathVariable Integer userPreferenceId) {
		
		return (userPreferenceService.getUserPreferenceDTOById(userPreferenceId));
	}

 	@RequestMapping(value = "/addUserPreference", method = RequestMethod.POST)
	public ResponseEntity<?> addUserPreference(@RequestBody UserPreferenceDTO userPreferenceDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = userPreferenceService.addUserPreference(userPreferenceDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/userPreferences")
	public ResponseEntity<UserPreferencePageDTO> getUserPreferences(UserPreferenceSearchDTO userPreferenceSearchDTO) {
 
		return userPreferenceService.getUserPreferences(userPreferenceSearchDTO);
	}	

	@RequestMapping(value = "/updateUserPreference", method = RequestMethod.POST)
	public ResponseEntity<?> updateUserPreference(@RequestBody UserPreferenceDTO userPreferenceDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = userPreferenceService.updateUserPreference(userPreferenceDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
