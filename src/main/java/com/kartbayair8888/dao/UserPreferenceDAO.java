package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.UserPreference;





public interface UserPreferenceDAO extends GenericDAO<UserPreference, Integer> {
  
	List<UserPreference> findAll();
	






}


