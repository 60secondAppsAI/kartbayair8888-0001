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
import com.kartbayair8888.dao.SearchHistoryDAO;
import com.kartbayair8888.domain.SearchHistory;
import com.kartbayair8888.dto.SearchHistoryDTO;
import com.kartbayair8888.dto.SearchHistorySearchDTO;
import com.kartbayair8888.dto.SearchHistoryPageDTO;
import com.kartbayair8888.dto.SearchHistoryConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.SearchHistoryService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class SearchHistoryServiceImpl extends GenericServiceImpl<SearchHistory, Integer> implements SearchHistoryService {

    private final static Logger logger = LoggerFactory.getLogger(SearchHistoryServiceImpl.class);

	@Autowired
	SearchHistoryDAO searchHistoryDao;

	


	@Override
	public GenericDAO<SearchHistory, Integer> getDAO() {
		return (GenericDAO<SearchHistory, Integer>) searchHistoryDao;
	}
	
	public List<SearchHistory> findAll () {
		List<SearchHistory> searchHistorys = searchHistoryDao.findAll();
		
		return searchHistorys;	
		
	}

	public ResultDTO addSearchHistory(SearchHistoryDTO searchHistoryDTO, RequestDTO requestDTO) {

		SearchHistory searchHistory = new SearchHistory();

		searchHistory.setSearchHistoryId(searchHistoryDTO.getSearchHistoryId());


		searchHistory.setSearchQuery(searchHistoryDTO.getSearchQuery());


		searchHistory.setSearchDate(searchHistoryDTO.getSearchDate());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		searchHistory = searchHistoryDao.save(searchHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<SearchHistory> getAllSearchHistorys(Pageable pageable) {
		return searchHistoryDao.findAll(pageable);
	}

	public Page<SearchHistory> getAllSearchHistorys(Specification<SearchHistory> spec, Pageable pageable) {
		return searchHistoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<SearchHistoryPageDTO> getSearchHistorys(SearchHistorySearchDTO searchHistorySearchDTO) {
	
			Integer searchHistoryId = searchHistorySearchDTO.getSearchHistoryId(); 
 			String searchQuery = searchHistorySearchDTO.getSearchQuery(); 
   			String sortBy = searchHistorySearchDTO.getSortBy();
			String sortOrder = searchHistorySearchDTO.getSortOrder();
			String searchQuery = searchHistorySearchDTO.getSearchQuery();
			Integer page = searchHistorySearchDTO.getPage();
			Integer size = searchHistorySearchDTO.getSize();

	        Specification<SearchHistory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, searchHistoryId, "searchHistoryId"); 
			
			spec = ControllerUtils.andIfNecessary(spec, searchQuery, "searchQuery"); 
			
 			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

             cb.like(cb.lower(root.get("searchQuery")), "%" + searchQuery.toLowerCase() + "%") 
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

		Page<SearchHistory> searchHistorys = this.getAllSearchHistorys(spec, pageable);
		
		//System.out.println(String.valueOf(searchHistorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(searchHistorys.getTotalPages()));
		
		List<SearchHistory> searchHistorysList = searchHistorys.getContent();
		
		SearchHistoryConvertCriteriaDTO convertCriteria = new SearchHistoryConvertCriteriaDTO();
		List<SearchHistoryDTO> searchHistoryDTOs = this.convertSearchHistorysToSearchHistoryDTOs(searchHistorysList,convertCriteria);
		
		SearchHistoryPageDTO searchHistoryPageDTO = new SearchHistoryPageDTO();
		searchHistoryPageDTO.setSearchHistorys(searchHistoryDTOs);
		searchHistoryPageDTO.setTotalElements(searchHistorys.getTotalElements());
		return ResponseEntity.ok(searchHistoryPageDTO);
	}

	public List<SearchHistoryDTO> convertSearchHistorysToSearchHistoryDTOs(List<SearchHistory> searchHistorys, SearchHistoryConvertCriteriaDTO convertCriteria) {
		
		List<SearchHistoryDTO> searchHistoryDTOs = new ArrayList<SearchHistoryDTO>();
		
		for (SearchHistory searchHistory : searchHistorys) {
			searchHistoryDTOs.add(convertSearchHistoryToSearchHistoryDTO(searchHistory,convertCriteria));
		}
		
		return searchHistoryDTOs;

	}
	
	public SearchHistoryDTO convertSearchHistoryToSearchHistoryDTO(SearchHistory searchHistory, SearchHistoryConvertCriteriaDTO convertCriteria) {
		
		SearchHistoryDTO searchHistoryDTO = new SearchHistoryDTO();
		
		searchHistoryDTO.setSearchHistoryId(searchHistory.getSearchHistoryId());

	
		searchHistoryDTO.setSearchQuery(searchHistory.getSearchQuery());

	
		searchHistoryDTO.setSearchDate(searchHistory.getSearchDate());

	

		
		return searchHistoryDTO;
	}

	public ResultDTO updateSearchHistory(SearchHistoryDTO searchHistoryDTO, RequestDTO requestDTO) {
		
		SearchHistory searchHistory = searchHistoryDao.getById(searchHistoryDTO.getSearchHistoryId());

		searchHistory.setSearchHistoryId(ControllerUtils.setValue(searchHistory.getSearchHistoryId(), searchHistoryDTO.getSearchHistoryId()));

		searchHistory.setSearchQuery(ControllerUtils.setValue(searchHistory.getSearchQuery(), searchHistoryDTO.getSearchQuery()));

		searchHistory.setSearchDate(ControllerUtils.setValue(searchHistory.getSearchDate(), searchHistoryDTO.getSearchDate()));



        searchHistory = searchHistoryDao.save(searchHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public SearchHistoryDTO getSearchHistoryDTOById(Integer searchHistoryId) {
	
		SearchHistory searchHistory = searchHistoryDao.getById(searchHistoryId);
			
		
		SearchHistoryConvertCriteriaDTO convertCriteria = new SearchHistoryConvertCriteriaDTO();
		return(this.convertSearchHistoryToSearchHistoryDTO(searchHistory,convertCriteria));
	}







}
