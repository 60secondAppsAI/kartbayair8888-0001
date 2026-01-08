package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.PropertyPhoto;
import com.kartbayair8888.dto.PropertyPhotoDTO;
import com.kartbayair8888.dto.PropertyPhotoSearchDTO;
import com.kartbayair8888.dto.PropertyPhotoPageDTO;
import com.kartbayair8888.dto.PropertyPhotoConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyPhotoService extends GenericService<PropertyPhoto, Integer> {

	List<PropertyPhoto> findAll();

	ResultDTO addPropertyPhoto(PropertyPhotoDTO propertyPhotoDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyPhoto(PropertyPhotoDTO propertyPhotoDTO, RequestDTO requestDTO);

    Page<PropertyPhoto> getAllPropertyPhotos(Pageable pageable);

    Page<PropertyPhoto> getAllPropertyPhotos(Specification<PropertyPhoto> spec, Pageable pageable);

	ResponseEntity<PropertyPhotoPageDTO> getPropertyPhotos(PropertyPhotoSearchDTO propertyPhotoSearchDTO);
	
	List<PropertyPhotoDTO> convertPropertyPhotosToPropertyPhotoDTOs(List<PropertyPhoto> propertyPhotos, PropertyPhotoConvertCriteriaDTO convertCriteria);

	PropertyPhotoDTO getPropertyPhotoDTOById(Integer propertyPhotoId);







}





