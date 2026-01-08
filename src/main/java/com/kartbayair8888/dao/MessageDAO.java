package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.Message;





public interface MessageDAO extends GenericDAO<Message, Integer> {
  
	List<Message> findAll();
	






}


