package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.CalendarEvent;
import com.kartbayair8888.dto.CalendarEventDTO;
import com.kartbayair8888.dto.CalendarEventSearchDTO;
import com.kartbayair8888.dto.CalendarEventPageDTO;
import com.kartbayair8888.dto.CalendarEventConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CalendarEventService extends GenericService<CalendarEvent, Integer> {

	List<CalendarEvent> findAll();

	ResultDTO addCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO);

	ResultDTO updateCalendarEvent(CalendarEventDTO calendarEventDTO, RequestDTO requestDTO);

    Page<CalendarEvent> getAllCalendarEvents(Pageable pageable);

    Page<CalendarEvent> getAllCalendarEvents(Specification<CalendarEvent> spec, Pageable pageable);

	ResponseEntity<CalendarEventPageDTO> getCalendarEvents(CalendarEventSearchDTO calendarEventSearchDTO);
	
	List<CalendarEventDTO> convertCalendarEventsToCalendarEventDTOs(List<CalendarEvent> calendarEvents, CalendarEventConvertCriteriaDTO convertCriteria);

	CalendarEventDTO getCalendarEventDTOById(Integer calendarEventId);







}





