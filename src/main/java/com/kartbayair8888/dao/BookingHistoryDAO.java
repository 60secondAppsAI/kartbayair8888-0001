package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.BookingHistory;





public interface BookingHistoryDAO extends GenericDAO<BookingHistory, Integer> {
  
	List<BookingHistory> findAll();
	






}


