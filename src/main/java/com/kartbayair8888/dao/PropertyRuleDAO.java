package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.PropertyRule;





public interface PropertyRuleDAO extends GenericDAO<PropertyRule, Integer> {
  
	List<PropertyRule> findAll();
	






}


