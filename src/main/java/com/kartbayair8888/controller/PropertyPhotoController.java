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

import com.kartbayair8888.domain.PropertyPhoto;
import com.kartbayair8888.dto.PropertyPhotoDTO;
import com.kartbayair8888.dto.PropertyPhotoSearchDTO;
import com.kartbayair8888.dto.PropertyPhotoPageDTO;
import com.kartbayair8888.service.PropertyPhotoService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/propertyPhoto")
@RestController
public class PropertyPhotoController {

	private final static Logger logger = LoggerFactory.getLogger(PropertyPhotoController.class);

	@Autowired
	PropertyPhotoService propertyPhotoService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<PropertyPhoto> getAll() {

		List<PropertyPhoto> propertyPhotos = propertyPhotoService.findAll();
		
		return propertyPhotos;	
	}

	@GetMapping(value = "/{propertyPhotoId}")
	@ResponseBody
	public PropertyPhotoDTO getPropertyPhoto(@PathVariable Integer propertyPhotoId) {
		
		return (propertyPhotoService.getPropertyPhotoDTOById(propertyPhotoId));
	}

 	@RequestMapping(value = "/addPropertyPhoto", method = RequestMethod.POST)
	public ResponseEntity<?> addPropertyPhoto(@RequestBody PropertyPhotoDTO propertyPhotoDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPhotoService.addPropertyPhoto(propertyPhotoDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/propertyPhotos")
	public ResponseEntity<PropertyPhotoPageDTO> getPropertyPhotos(PropertyPhotoSearchDTO propertyPhotoSearchDTO) {
 
		return propertyPhotoService.getPropertyPhotos(propertyPhotoSearchDTO);
	}	

	@RequestMapping(value = "/updatePropertyPhoto", method = RequestMethod.POST)
	public ResponseEntity<?> updatePropertyPhoto(@RequestBody PropertyPhotoDTO propertyPhotoDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = propertyPhotoService.updatePropertyPhoto(propertyPhotoDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
