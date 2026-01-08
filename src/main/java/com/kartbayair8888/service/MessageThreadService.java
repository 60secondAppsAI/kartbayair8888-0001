package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.MessageThread;
import com.kartbayair8888.dto.MessageThreadDTO;
import com.kartbayair8888.dto.MessageThreadSearchDTO;
import com.kartbayair8888.dto.MessageThreadPageDTO;
import com.kartbayair8888.dto.MessageThreadConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface MessageThreadService extends GenericService<MessageThread, Integer> {

	List<MessageThread> findAll();

	ResultDTO addMessageThread(MessageThreadDTO messageThreadDTO, RequestDTO requestDTO);

	ResultDTO updateMessageThread(MessageThreadDTO messageThreadDTO, RequestDTO requestDTO);

    Page<MessageThread> getAllMessageThreads(Pageable pageable);

    Page<MessageThread> getAllMessageThreads(Specification<MessageThread> spec, Pageable pageable);

	ResponseEntity<MessageThreadPageDTO> getMessageThreads(MessageThreadSearchDTO messageThreadSearchDTO);
	
	List<MessageThreadDTO> convertMessageThreadsToMessageThreadDTOs(List<MessageThread> messageThreads, MessageThreadConvertCriteriaDTO convertCriteria);

	MessageThreadDTO getMessageThreadDTOById(Integer messageThreadId);







}





