package com.kartbayair8888.dao;

import java.util.List;

import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.domain.PropertyPhoto;





public interface PropertyPhotoDAO extends GenericDAO<PropertyPhoto, Integer> {
  
	List<PropertyPhoto> findAll();
	






}


