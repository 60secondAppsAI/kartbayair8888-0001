package com.kartbayair8888.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.kartbayair8888.domain.SearchHistory;
import com.kartbayair8888.dto.SearchHistoryDTO;
import com.kartbayair8888.dto.SearchHistorySearchDTO;
import com.kartbayair8888.dto.SearchHistoryPageDTO;
import com.kartbayair8888.dto.SearchHistoryConvertCriteriaDTO;
import com.kartbayair8888.service.GenericService;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface SearchHistoryService extends GenericService<SearchHistory, Integer> {

	List<SearchHistory> findAll();

	ResultDTO addSearchHistory(SearchHistoryDTO searchHistoryDTO, RequestDTO requestDTO);

	ResultDTO updateSearchHistory(SearchHistoryDTO searchHistoryDTO, RequestDTO requestDTO);

    Page<SearchHistory> getAllSearchHistorys(Pageable pageable);

    Page<SearchHistory> getAllSearchHistorys(Specification<SearchHistory> spec, Pageable pageable);

	ResponseEntity<SearchHistoryPageDTO> getSearchHistorys(SearchHistorySearchDTO searchHistorySearchDTO);
	
	List<SearchHistoryDTO> convertSearchHistorysToSearchHistoryDTOs(List<SearchHistory> searchHistorys, SearchHistoryConvertCriteriaDTO convertCriteria);

	SearchHistoryDTO getSearchHistoryDTOById(Integer searchHistoryId);







}





