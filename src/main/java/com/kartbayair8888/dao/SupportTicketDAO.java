package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.SupportTicket;





public interface SupportTicketDAO extends GenericDAO<SupportTicket, Integer> {
  
	List<SupportTicket> findAll();
	






}


