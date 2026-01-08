package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.WishList;





public interface WishListDAO extends GenericDAO<WishList, Integer> {
  
	List<WishList> findAll();
	






}


