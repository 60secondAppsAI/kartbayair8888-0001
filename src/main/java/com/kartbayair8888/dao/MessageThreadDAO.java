package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.MessageThread;





public interface MessageThreadDAO extends GenericDAO<MessageThread, Integer> {
  
	List<MessageThread> findAll();
	






}


