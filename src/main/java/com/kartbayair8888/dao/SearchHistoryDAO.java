package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.SearchHistory;





public interface SearchHistoryDAO extends GenericDAO<SearchHistory, Integer> {
  
	List<SearchHistory> findAll();
	






}


