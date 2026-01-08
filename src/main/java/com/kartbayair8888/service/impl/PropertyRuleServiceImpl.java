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
import com.kartbayair8888.dao.PropertyRuleDAO;
import com.kartbayair8888.domain.PropertyRule;
import com.kartbayair8888.dto.PropertyRuleDTO;
import com.kartbayair8888.dto.PropertyRuleSearchDTO;
import com.kartbayair8888.dto.PropertyRulePageDTO;
import com.kartbayair8888.dto.PropertyRuleConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.PropertyRuleService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class PropertyRuleServiceImpl extends GenericServiceImpl<PropertyRule, Integer> implements PropertyRuleService {

    private final static Logger logger = LoggerFactory.getLogger(PropertyRuleServiceImpl.class);

	@Autowired
	PropertyRuleDAO propertyRuleDao;

	


	@Override
	public GenericDAO<PropertyRule, Integer> getDAO() {
		return (GenericDAO<PropertyRule, Integer>) propertyRuleDao;
	}
	
	public List<PropertyRule> findAll () {
		List<PropertyRule> propertyRules = propertyRuleDao.findAll();
		
		return propertyRules;	
		
	}

	public ResultDTO addPropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO) {

		PropertyRule propertyRule = new PropertyRule();

		propertyRule.setPropertyRuleId(propertyRuleDTO.getPropertyRuleId());


		propertyRule.setRuleDescription(propertyRuleDTO.getRuleDescription());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		propertyRule = propertyRuleDao.save(propertyRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<PropertyRule> getAllPropertyRules(Pageable pageable) {
		return propertyRuleDao.findAll(pageable);
	}

	public Page<PropertyRule> getAllPropertyRules(Specification<PropertyRule> spec, Pageable pageable) {
		return propertyRuleDao.findAll(spec, pageable);
	}

	public ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO) {
	
			Integer propertyRuleId = propertyRuleSearchDTO.getPropertyRuleId(); 
 			String ruleDescription = propertyRuleSearchDTO.getRuleDescription(); 
 			String sortBy = propertyRuleSearchDTO.getSortBy();
			String sortOrder = propertyRuleSearchDTO.getSortOrder();
			String searchQuery = propertyRuleSearchDTO.getSearchQuery();
			Integer page = propertyRuleSearchDTO.getPage();
			Integer size = propertyRuleSearchDTO.getSize();

	        Specification<PropertyRule> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, propertyRuleId, "propertyRuleId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, ruleDescription, "ruleDescription"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("ruleDescription")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<PropertyRule> propertyRules = this.getAllPropertyRules(spec, pageable);
		
		//System.out.println(String.valueOf(propertyRules.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(propertyRules.getTotalPages()));
		
		List<PropertyRule> propertyRulesList = propertyRules.getContent();
		
		PropertyRuleConvertCriteriaDTO convertCriteria = new PropertyRuleConvertCriteriaDTO();
		List<PropertyRuleDTO> propertyRuleDTOs = this.convertPropertyRulesToPropertyRuleDTOs(propertyRulesList,convertCriteria);
		
		PropertyRulePageDTO propertyRulePageDTO = new PropertyRulePageDTO();
		propertyRulePageDTO.setPropertyRules(propertyRuleDTOs);
		propertyRulePageDTO.setTotalElements(propertyRules.getTotalElements());
		return ResponseEntity.ok(propertyRulePageDTO);
	}

	public List<PropertyRuleDTO> convertPropertyRulesToPropertyRuleDTOs(List<PropertyRule> propertyRules, PropertyRuleConvertCriteriaDTO convertCriteria) {
		
		List<PropertyRuleDTO> propertyRuleDTOs = new ArrayList<PropertyRuleDTO>();
		
		for (PropertyRule propertyRule : propertyRules) {
			propertyRuleDTOs.add(convertPropertyRuleToPropertyRuleDTO(propertyRule,convertCriteria));
		}
		
		return propertyRuleDTOs;

	}
	
	public PropertyRuleDTO convertPropertyRuleToPropertyRuleDTO(PropertyRule propertyRule, PropertyRuleConvertCriteriaDTO convertCriteria) {
		
		PropertyRuleDTO propertyRuleDTO = new PropertyRuleDTO();
		
		propertyRuleDTO.setPropertyRuleId(propertyRule.getPropertyRuleId());

	
		propertyRuleDTO.setRuleDescription(propertyRule.getRuleDescription());

	

		
		return propertyRuleDTO;
	}

	public ResultDTO updatePropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO) {
		
		PropertyRule propertyRule = propertyRuleDao.getById(propertyRuleDTO.getPropertyRuleId());

		propertyRule.setPropertyRuleId(ControllerUtils.setValue(propertyRule.getPropertyRuleId(), propertyRuleDTO.getPropertyRuleId()));

		propertyRule.setRuleDescription(ControllerUtils.setValue(propertyRule.getRuleDescription(), propertyRuleDTO.getRuleDescription()));



        propertyRule = propertyRuleDao.save(propertyRule);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public PropertyRuleDTO getPropertyRuleDTOById(Integer propertyRuleId) {
	
		PropertyRule propertyRule = propertyRuleDao.getById(propertyRuleId);
			
		
		PropertyRuleConvertCriteriaDTO convertCriteria = new PropertyRuleConvertCriteriaDTO();
		return(this.convertPropertyRuleToPropertyRuleDTO(propertyRule,convertCriteria));
	}







}
