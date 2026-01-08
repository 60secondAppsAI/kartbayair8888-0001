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
import com.kartbayair8888.dao.CalendarEventDAO;
import com.kartbayair8888.domain.CalendarEvent;
import com.kartbayair8888.dto.CalendarEventDTO;
import com.kartbayair8888.dto.CalendarEventSearchDTO;
import com.kartbayair8888.dto.CalendarEventPageDTO;
import com.kartbayair8888.dto.CalendarEventConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.CalendarEventService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class CalendarEventServiceImpl extends GenericServiceImpl<CalendarEvent, Integer> implements CalendarEventService {

    private final static Logger logger = LoggerFactory.getLogger(CalendarEventServiceImpl.class);

	@Autowired
	CalendarEventDAO calendarEventDao;

	


	@Override
	public GenericDAO<CalendarEvent, Integer> getDAO() {
		return (GenericDAO<CalendarEvent, Integer>) calendarEventDao;
	}
	
	public List<CalendarEvent> findAll () {
		List<CalendarEvent> calendarEvents = calendarEventDao.findAll();
		
		return calendarEvents;	
		
	}

	public ResultDTO addCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO) {

		CalendarEvent calendarEvent = new CalendarEvent();

		calendarEvent.setCalendarEventId(calendarEventDTO.getCalendarEventId());


		calendarEvent.setEventDate(calendarEventDTO.getEventDate());


		calendarEvent.setEventType(calendarEventDTO.getEventType());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		calendarEvent = calendarEventDao.save(calendarEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CalendarEvent> getAllCalendarEvents(Pageable pageable) {
		return calendarEventDao.findAll(pageable);
	}

	public Page<CalendarEvent> getAllCalendarEvents(Specification<CalendarEvent> spec, Pageable pageable) {
		return calendarEventDao.findAll(spec, pageable);
	}

	public ResponseEntity<CalendarEventPageDTO> getCalendarEvents(CalendarEventSearchDTO calendarEventSearchDTO) {
	
			Integer calendarEventId = calendarEventSearchDTO.getCalendarEventId(); 
   			String eventType = calendarEventSearchDTO.getEventType(); 
 			String sortBy = calendarEventSearchDTO.getSortBy();
			String sortOrder = calendarEventSearchDTO.getSortOrder();
			String searchQuery = calendarEventSearchDTO.getSearchQuery();
			Integer page = calendarEventSearchDTO.getPage();
			Integer size = calendarEventSearchDTO.getSize();

	        Specification<CalendarEvent> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, calendarEventId, "calendarEventId"); 
			
 			
			spec = ControllerUtils.andIfNecessary(spec, eventType, "eventType"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("eventType")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<CalendarEvent> calendarEvents = this.getAllCalendarEvents(spec, pageable);
		
		//System.out.println(String.valueOf(calendarEvents.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(calendarEvents.getTotalPages()));
		
		List<CalendarEvent> calendarEventsList = calendarEvents.getContent();
		
		CalendarEventConvertCriteriaDTO convertCriteria = new CalendarEventConvertCriteriaDTO();
		List<CalendarEventDTO> calendarEventDTOs = this.convertCalendarEventsToCalendarEventDTOs(calendarEventsList,convertCriteria);
		
		CalendarEventPageDTO calendarEventPageDTO = new CalendarEventPageDTO();
		calendarEventPageDTO.setCalendarEvents(calendarEventDTOs);
		calendarEventPageDTO.setTotalElements(calendarEvents.getTotalElements());
		return ResponseEntity.ok(calendarEventPageDTO);
	}

	public List<CalendarEventDTO> convertCalendarEventsToCalendarEventDTOs(List<CalendarEvent> calendarEvents, CalendarEventConvertCriteriaDTO convertCriteria) {
		
		List<CalendarEventDTO> calendarEventDTOs = new ArrayList<CalendarEventDTO>();
		
		for (CalendarEvent calendarEvent : calendarEvents) {
			calendarEventDTOs.add(convertCalendarEventToCalendarEventDTO(calendarEvent,convertCriteria));
		}
		
		return calendarEventDTOs;

	}
	
	public CalendarEventDTO convertCalendarEventToCalendarEventDTO(CalendarEvent calendarEvent, CalendarEventConvertCriteriaDTO convertCriteria) {
		
		CalendarEventDTO calendarEventDTO = new CalendarEventDTO();
		
		calendarEventDTO.setCalendarEventId(calendarEvent.getCalendarEventId());

	
		calendarEventDTO.setEventDate(calendarEvent.getEventDate());

	
		calendarEventDTO.setEventType(calendarEvent.getEventType());

	

		
		return calendarEventDTO;
	}

	public ResultDTO updateCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO) {
		
		CalendarEvent calendarEvent = calendarEventDao.getById(calendarEventDTO.getCalendarEventId());

		calendarEvent.setCalendarEventId(ControllerUtils.setValue(calendarEvent.getCalendarEventId(), calendarEventDTO.getCalendarEventId()));

		calendarEvent.setEventDate(ControllerUtils.setValue(calendarEvent.getEventDate(), calendarEventDTO.getEventDate()));

		calendarEvent.setEventType(ControllerUtils.setValue(calendarEvent.getEventType(), calendarEventDTO.getEventType()));



        calendarEvent = calendarEventDao.save(calendarEvent);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CalendarEventDTO getCalendarEventDTOById(Integer calendarEventId) {
	
		CalendarEvent calendarEvent = calendarEventDao.getById(calendarEventId);
			
		
		CalendarEventConvertCriteriaDTO convertCriteria = new CalendarEventConvertCriteriaDTO();
		return(this.convertCalendarEventToCalendarEventDTO(calendarEvent,convertCriteria));
	}







}
