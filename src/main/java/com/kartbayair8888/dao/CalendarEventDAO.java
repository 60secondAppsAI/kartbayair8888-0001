package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.CalendarEvent;





public interface CalendarEventDAO extends GenericDAO<CalendarEvent, Integer> {
  
	List<CalendarEvent> findAll();
	






}


