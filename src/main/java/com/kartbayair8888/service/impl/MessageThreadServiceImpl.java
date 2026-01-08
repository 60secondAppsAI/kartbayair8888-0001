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
import com.kartbayair8888.dao.MessageThreadDAO;
import com.kartbayair8888.domain.MessageThread;
import com.kartbayair8888.dto.MessageThreadDTO;
import com.kartbayair8888.dto.MessageThreadSearchDTO;
import com.kartbayair8888.dto.MessageThreadPageDTO;
import com.kartbayair8888.dto.MessageThreadConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.MessageThreadService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class MessageThreadServiceImpl extends GenericServiceImpl<MessageThread, Integer> implements MessageThreadService {

    private final static Logger logger = LoggerFactory.getLogger(MessageThreadServiceImpl.class);

	@Autowired
	MessageThreadDAO messageThreadDao;

	


	@Override
	public GenericDAO<MessageThread, Integer> getDAO() {
		return (GenericDAO<MessageThread, Integer>) messageThreadDao;
	}
	
	public List<MessageThread> findAll () {
		List<MessageThread> messageThreads = messageThreadDao.findAll();
		
		return messageThreads;	
		
	}

	public ResultDTO addMessageThread(MessageThreadDTO messageThreadDTO, RequestDTO requestDTO) {

		MessageThread messageThread = new MessageThread();

		messageThread.setMessageThreadId(messageThreadDTO.getMessageThreadId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		messageThread = messageThreadDao.save(messageThread);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<MessageThread> getAllMessageThreads(Pageable pageable) {
		return messageThreadDao.findAll(pageable);
	}

	public Page<MessageThread> getAllMessageThreads(Specification<MessageThread> spec, Pageable pageable) {
		return messageThreadDao.findAll(spec, pageable);
	}

	public ResponseEntity<MessageThreadPageDTO> getMessageThreads(MessageThreadSearchDTO messageThreadSearchDTO) {
	
			Integer messageThreadId = messageThreadSearchDTO.getMessageThreadId(); 
 			String sortBy = messageThreadSearchDTO.getSortBy();
			String sortOrder = messageThreadSearchDTO.getSortOrder();
			String searchQuery = messageThreadSearchDTO.getSearchQuery();
			Integer page = messageThreadSearchDTO.getPage();
			Integer size = messageThreadSearchDTO.getSize();

	        Specification<MessageThread> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, messageThreadId, "messageThreadId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<MessageThread> messageThreads = this.getAllMessageThreads(spec, pageable);
		
		//System.out.println(String.valueOf(messageThreads.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(messageThreads.getTotalPages()));
		
		List<MessageThread> messageThreadsList = messageThreads.getContent();
		
		MessageThreadConvertCriteriaDTO convertCriteria = new MessageThreadConvertCriteriaDTO();
		List<MessageThreadDTO> messageThreadDTOs = this.convertMessageThreadsToMessageThreadDTOs(messageThreadsList,convertCriteria);
		
		MessageThreadPageDTO messageThreadPageDTO = new MessageThreadPageDTO();
		messageThreadPageDTO.setMessageThreads(messageThreadDTOs);
		messageThreadPageDTO.setTotalElements(messageThreads.getTotalElements());
		return ResponseEntity.ok(messageThreadPageDTO);
	}

	public List<MessageThreadDTO> convertMessageThreadsToMessageThreadDTOs(List<MessageThread> messageThreads, MessageThreadConvertCriteriaDTO convertCriteria) {
		
		List<MessageThreadDTO> messageThreadDTOs = new ArrayList<MessageThreadDTO>();
		
		for (MessageThread messageThread : messageThreads) {
			messageThreadDTOs.add(convertMessageThreadToMessageThreadDTO(messageThread,convertCriteria));
		}
		
		return messageThreadDTOs;

	}
	
	public MessageThreadDTO convertMessageThreadToMessageThreadDTO(MessageThread messageThread, MessageThreadConvertCriteriaDTO convertCriteria) {
		
		MessageThreadDTO messageThreadDTO = new MessageThreadDTO();
		
		messageThreadDTO.setMessageThreadId(messageThread.getMessageThreadId());

	

		
		return messageThreadDTO;
	}

	public ResultDTO updateMessageThread(MessageThreadDTO messageThreadDTO, RequestDTO requestDTO) {
		
		MessageThread messageThread = messageThreadDao.getById(messageThreadDTO.getMessageThreadId());

		messageThread.setMessageThreadId(ControllerUtils.setValue(messageThread.getMessageThreadId(), messageThreadDTO.getMessageThreadId()));



        messageThread = messageThreadDao.save(messageThread);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public MessageThreadDTO getMessageThreadDTOById(Integer messageThreadId) {
	
		MessageThread messageThread = messageThreadDao.getById(messageThreadId);
			
		
		MessageThreadConvertCriteriaDTO convertCriteria = new MessageThreadConvertCriteriaDTO();
		return(this.convertMessageThreadToMessageThreadDTO(messageThread,convertCriteria));
	}







}
