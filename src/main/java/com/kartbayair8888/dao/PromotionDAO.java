package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.Promotion;





public interface PromotionDAO extends GenericDAO<Promotion, Integer> {
  
	List<Promotion> findAll();
	






}


