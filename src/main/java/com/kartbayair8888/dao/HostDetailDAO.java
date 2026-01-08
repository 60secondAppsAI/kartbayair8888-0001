package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.HostDetail;





public interface HostDetailDAO extends GenericDAO<HostDetail, Integer> {
  
	List<HostDetail> findAll();
	






}


