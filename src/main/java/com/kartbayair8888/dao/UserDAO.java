package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.User;

import java.util.Optional;




public interface UserDAO extends GenericDAO<User, Integer> {
  
	List<User> findAll();
	






}


