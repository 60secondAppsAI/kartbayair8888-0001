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

import com.kartbayair8888.domain.SearchHistory;
import com.kartbayair8888.dto.SearchHistoryDTO;
import com.kartbayair8888.dto.SearchHistorySearchDTO;
import com.kartbayair8888.dto.SearchHistoryPageDTO;
import com.kartbayair8888.service.SearchHistoryService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/searchHistory")
@RestController
public class SearchHistoryController {

	private final static Logger logger = LoggerFactory.getLogger(SearchHistoryController.class);

	@Autowired
	SearchHistoryService searchHistoryService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<SearchHistory> getAll() {

		List<SearchHistory> searchHistorys = searchHistoryService.findAll();
		
		return searchHistorys;	
	}

	@GetMapping(value = "/{searchHistoryId}")
	@ResponseBody
	public SearchHistoryDTO getSearchHistory(@PathVariable Integer searchHistoryId) {
		
		return (searchHistoryService.getSearchHistoryDTOById(searchHistoryId));
	}

 	@RequestMapping(value = "/addSearchHistory", method = RequestMethod.POST)
	public ResponseEntity<?> addSearchHistory(@RequestBody SearchHistoryDTO searchHistoryDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = searchHistoryService.addSearchHistory(searchHistoryDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/searchHistorys")
	public ResponseEntity<SearchHistoryPageDTO> getSearchHistorys(SearchHistorySearchDTO searchHistorySearchDTO) {
 
		return searchHistoryService.getSearchHistorys(searchHistorySearchDTO);
	}	

	@RequestMapping(value = "/updateSearchHistory", method = RequestMethod.POST)
	public ResponseEntity<?> updateSearchHistory(@RequestBody SearchHistoryDTO searchHistoryDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = searchHistoryService.updateSearchHistory(searchHistoryDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
