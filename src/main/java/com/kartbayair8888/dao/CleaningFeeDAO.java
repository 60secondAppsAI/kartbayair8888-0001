package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.CleaningFee;





public interface CleaningFeeDAO extends GenericDAO<CleaningFee, Integer> {
  
	List<CleaningFee> findAll();
	






}


