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

import com.kartbayair8888.domain.HostDetail;
import com.kartbayair8888.dto.HostDetailDTO;
import com.kartbayair8888.dto.HostDetailSearchDTO;
import com.kartbayair8888.dto.HostDetailPageDTO;
import com.kartbayair8888.service.HostDetailService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/hostDetail")
@RestController
public class HostDetailController {

	private final static Logger logger = LoggerFactory.getLogger(HostDetailController.class);

	@Autowired
	HostDetailService hostDetailService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<HostDetail> getAll() {

		List<HostDetail> hostDetails = hostDetailService.findAll();
		
		return hostDetails;	
	}

	@GetMapping(value = "/{hostDetailId}")
	@ResponseBody
	public HostDetailDTO getHostDetail(@PathVariable Integer hostDetailId) {
		
		return (hostDetailService.getHostDetailDTOById(hostDetailId));
	}

 	@RequestMapping(value = "/addHostDetail", method = RequestMethod.POST)
	public ResponseEntity<?> addHostDetail(@RequestBody HostDetailDTO hostDetailDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostDetailService.addHostDetail(hostDetailDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/hostDetails")
	public ResponseEntity<HostDetailPageDTO> getHostDetails(HostDetailSearchDTO hostDetailSearchDTO) {
 
		return hostDetailService.getHostDetails(hostDetailSearchDTO);
	}	

	@RequestMapping(value = "/updateHostDetail", method = RequestMethod.POST)
	public ResponseEntity<?> updateHostDetail(@RequestBody HostDetailDTO hostDetailDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = hostDetailService.updateHostDetail(hostDetailDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
