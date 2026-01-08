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

import com.kartbayair8888.domain.MessageThread;
import com.kartbayair8888.dto.MessageThreadDTO;
import com.kartbayair8888.dto.MessageThreadSearchDTO;
import com.kartbayair8888.dto.MessageThreadPageDTO;
import com.kartbayair8888.service.MessageThreadService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/messageThread")
@RestController
public class MessageThreadController {

	private final static Logger logger = LoggerFactory.getLogger(MessageThreadController.class);

	@Autowired
	MessageThreadService messageThreadService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<MessageThread> getAll() {

		List<MessageThread> messageThreads = messageThreadService.findAll();
		
		return messageThreads;	
	}

	@GetMapping(value = "/{messageThreadId}")
	@ResponseBody
	public MessageThreadDTO getMessageThread(@PathVariable Integer messageThreadId) {
		
		return (messageThreadService.getMessageThreadDTOById(messageThreadId));
	}

 	@RequestMapping(value = "/addMessageThread", method = RequestMethod.POST)
	public ResponseEntity<?> addMessageThread(@RequestBody MessageThreadDTO messageThreadDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = messageThreadService.addMessageThread(messageThreadDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/messageThreads")
	public ResponseEntity<MessageThreadPageDTO> getMessageThreads(MessageThreadSearchDTO messageThreadSearchDTO) {
 
		return messageThreadService.getMessageThreads(messageThreadSearchDTO);
	}	

	@RequestMapping(value = "/updateMessageThread", method = RequestMethod.POST)
	public ResponseEntity<?> updateMessageThread(@RequestBody MessageThreadDTO messageThreadDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = messageThreadService.updateMessageThread(messageThreadDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
