package com.kartbayair8888.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.kartbayair8888.dao.GenericDAO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.service.impl.GenericServiceImpl;
import com.kartbayair8888.dao.PropertyPhotoDAO;
import com.kartbayair8888.domain.PropertyPhoto;
import com.kartbayair8888.dto.PropertyPhotoDTO;
import com.kartbayair8888.dto.PropertyPhotoSearchDTO;
import com.kartbayair8888.dto.PropertyPhotoPageDTO;
import com.kartbayair8888.dto.PropertyPhotoConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.PropertyPhotoService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class PropertyPhotoServiceImpl extends GenericServiceImpl<PropertyPhoto, Integer> implements PropertyPhotoService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyPhotoServiceImpl.class);

	@Autowired
	PropertyPhotoDAO propertyPhotoDao;

	


	@Override
	public GenericDAO<PropertyPhoto, Integer> getDAO() {
		return (GenericDAO<PropertyPhoto, Integer>) propertyPhotoDao;
	}
	
	public List<PropertyPhoto> findAll () {
		List<PropertyPhoto> propertyPhotos = propertyPhotoDao.findAll();
		
		return propertyPhotos;	
		
	}

	public ResultDTO addPropertyPhoto(PropertyPhotoDTO propertyPhotoDTO, RequestDTO requestDTO) {

		PropertyPhoto propertyPhoto = new PropertyPhoto();

		propertyPhoto.setPropertyPhotoId(propertyPhotoDTO.getPropertyPhotoId());


		propertyPhoto.setImageUrl(propertyPhotoDTO.getImageUrl());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		propertyPhoto = propertyPhotoDao.save(propertyPhoto);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyPhoto> getAllPropertyPhotos(Pageable pageable) {
		return propertyPhotoDao.findAll(pageable);
	}

	public Page<PropertyPhoto> getAllPropertyPhotos(Specification<PropertyPhoto> spec, Pageable pageable) {
		return propertyPhotoDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyPhotoPageDTO> getPropertyPhotos(PropertyPhotoSearchDTO propertyPhotoSearchDTO) {
	
			Integer propertyPhotoId = propertyPhotoSearchDTO.getPropertyPhotoId(); 
 			String imageUrl = propertyPhotoSearchDTO.getImageUrl(); 
 			String sortBy = propertyPhotoSearchDTO.getSortBy();
			String sortOrder = propertyPhotoSearchDTO.getSortOrder();
			String searchQuery = propertyPhotoSearchDTO.getSearchQuery();
			Integer page = propertyPhotoSearchDTO.getPage();
			Integer size = propertyPhotoSearchDTO.getSize();

	        Specification<PropertyPhoto> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyPhotoId, "propertyPhotoId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, imageUrl, "imageUrl"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("imageUrl")), "%" + searchQuery.toLowerCase() + "%") 
		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<PropertyPhoto> propertyPhotos = this.getAllPropertyPhotos(spec, pageable);
		
		//System.out.println(String.valueOf(propertyPhotos.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyPhotos.getTotalPages()));
		
		List<PropertyPhoto> propertyPhotosList = propertyPhotos.getContent();
		
		PropertyPhotoConvertCriteriaDTO convertCriteria = new PropertyPhotoConvertCriteriaDTO();
		List<PropertyPhotoDTO> propertyPhotoDTOs = this.convertPropertyPhotosToPropertyPhotoDTOs(propertyPhotosList,convertCriteria);
		
		PropertyPhotoPageDTO propertyPhotoPageDTO = new PropertyPhotoPageDTO();
		propertyPhotoPageDTO.setPropertyPhotos(propertyPhotoDTOs);
		propertyPhotoPageDTO.setTotalElements(propertyPhotos.getTotalElements());
		return ResponseEntity.ok(propertyPhotoPageDTO);
	}

	public List<PropertyPhotoDTO> convertPropertyPhotosToPropertyPhotoDTOs(List<PropertyPhoto> propertyPhotos, PropertyPhotoConvertCriteriaDTO convertCriteria) {
		
		List<PropertyPhotoDTO> propertyPhotoDTOs = new ArrayList<PropertyPhotoDTO>();
		
		for (PropertyPhoto propertyPhoto : propertyPhotos) {
			propertyPhotoDTOs.add(convertPropertyPhotoToPropertyPhotoDTO(propertyPhoto,convertCriteria));
		}
		
		return propertyPhotoDTOs;

	}
	
	public PropertyPhotoDTO convertPropertyPhotoToPropertyPhotoDTO(PropertyPhoto propertyPhoto, PropertyPhotoConvertCriteriaDTO convertCriteria) {
		
		PropertyPhotoDTO propertyPhotoDTO = new PropertyPhotoDTO();
		
		propertyPhotoDTO.setPropertyPhotoId(propertyPhoto.getPropertyPhotoId());

	
		propertyPhotoDTO.setImageUrl(propertyPhoto.getImageUrl());

	

		
		return propertyPhotoDTO;
	}

	public ResultDTO updatePropertyPhoto(PropertyPhotoDTO propertyPhotoDTO, RequestDTO requestDTO) {
		
		PropertyPhoto propertyPhoto = propertyPhotoDao.getById(propertyPhotoDTO.getPropertyPhotoId());

		propertyPhoto.setPropertyPhotoId(ControllerUtils.setValue(propertyPhoto.getPropertyPhotoId(), propertyPhotoDTO.getPropertyPhotoId()));

		propertyPhoto.setImageUrl(ControllerUtils.setValue(propertyPhoto.getImageUrl(), propertyPhotoDTO.getImageUrl()));



        propertyPhoto = propertyPhotoDao.save(propertyPhoto);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyPhotoDTO getPropertyPhotoDTOById(Integer propertyPhotoId) {
	
		PropertyPhoto propertyPhoto = propertyPhotoDao.getById(propertyPhotoId);
			
		
		PropertyPhotoConvertCriteriaDTO convertCriteria = new PropertyPhotoConvertCriteriaDTO();
		return(this.convertPropertyPhotoToPropertyPhotoDTO(propertyPhoto,convertCriteria));
	}







}
