package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.PropertyRule;
import com.kartbayair8888.dto.PropertyRuleDTO;
import com.kartbayair8888.dto.PropertyRuleSearchDTO;
import com.kartbayair8888.dto.PropertyRulePageDTO;
import com.kartbayair8888.dto.PropertyRuleConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface PropertyRuleService extends GenericService<PropertyRule, Integer> {

	List<PropertyRule> findAll();

	ResultDTO addPropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

	ResultDTO updatePropertyRule(PropertyRuleDTO propertyRuleDTO, RequestDTO requestDTO);

    Page<PropertyRule> getAllPropertyRules(Pageable pageable);

    Page<PropertyRule> getAllPropertyRules(Specification<PropertyRule> spec, Pageable pageable);

	ResponseEntity<PropertyRulePageDTO> getPropertyRules(PropertyRuleSearchDTO propertyRuleSearchDTO);
	
	List<PropertyRuleDTO> convertPropertyRulesToPropertyRuleDTOs(List<PropertyRule> propertyRules, PropertyRuleConvertCriteriaDTO convertCriteria);

	PropertyRuleDTO getPropertyRuleDTOById(Integer propertyRuleId);







}





