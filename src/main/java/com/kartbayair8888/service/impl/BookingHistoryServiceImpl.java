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
import com.kartbayair8888.dao.BookingHistoryDAO;
import com.kartbayair8888.domain.BookingHistory;
import com.kartbayair8888.dto.BookingHistoryDTO;
import com.kartbayair8888.dto.BookingHistorySearchDTO;
import com.kartbayair8888.dto.BookingHistoryPageDTO;
import com.kartbayair8888.dto.BookingHistoryConvertCriteriaDTO;
import com.kartbayair8888.dto.common.RequestDTO;
import com.kartbayair8888.dto.common.ResultDTO;
import com.kartbayair8888.service.BookingHistoryService;
import com.kartbayair8888.util.ControllerUtils;





@Service
public class BookingHistoryServiceImpl extends GenericServiceImpl<BookingHistory, Integer> implements BookingHistoryService {

    private final static Logger logger = LoggerFactory.getLogger(BookingHistoryServiceImpl.class);

	@Autowired
	BookingHistoryDAO bookingHistoryDao;

	


	@Override
	public GenericDAO<BookingHistory, Integer> getDAO() {
		return (GenericDAO<BookingHistory, Integer>) bookingHistoryDao;
	}
	
	public List<BookingHistory> findAll () {
		List<BookingHistory> bookingHistorys = bookingHistoryDao.findAll();
		
		return bookingHistorys;	
		
	}

	public ResultDTO addBookingHistory(BookingHistoryDTO bookingHistoryDTO, RequestDTO requestDTO) {

		BookingHistory bookingHistory = new BookingHistory();

		bookingHistory.setBookingHistoryId(bookingHistoryDTO.getBookingHistoryId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		bookingHistory = bookingHistoryDao.save(bookingHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<BookingHistory> getAllBookingHistorys(Pageable pageable) {
		return bookingHistoryDao.findAll(pageable);
	}

	public Page<BookingHistory> getAllBookingHistorys(Specification<BookingHistory> spec, Pageable pageable) {
		return bookingHistoryDao.findAll(spec, pageable);
	}

	public ResponseEntity<BookingHistoryPageDTO> getBookingHistorys(BookingHistorySearchDTO bookingHistorySearchDTO) {
	
			Integer bookingHistoryId = bookingHistorySearchDTO.getBookingHistoryId(); 
 			String sortBy = bookingHistorySearchDTO.getSortBy();
			String sortOrder = bookingHistorySearchDTO.getSortOrder();
			String searchQuery = bookingHistorySearchDTO.getSearchQuery();
			Integer page = bookingHistorySearchDTO.getPage();
			Integer size = bookingHistorySearchDTO.getSize();

	        Specification<BookingHistory> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, bookingHistoryId, "bookingHistoryId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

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

		Page<BookingHistory> bookingHistorys = this.getAllBookingHistorys(spec, pageable);
		
		//System.out.println(String.valueOf(bookingHistorys.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(bookingHistorys.getTotalPages()));
		
		List<BookingHistory> bookingHistorysList = bookingHistorys.getContent();
		
		BookingHistoryConvertCriteriaDTO convertCriteria = new BookingHistoryConvertCriteriaDTO();
		List<BookingHistoryDTO> bookingHistoryDTOs = this.convertBookingHistorysToBookingHistoryDTOs(bookingHistorysList,convertCriteria);
		
		BookingHistoryPageDTO bookingHistoryPageDTO = new BookingHistoryPageDTO();
		bookingHistoryPageDTO.setBookingHistorys(bookingHistoryDTOs);
		bookingHistoryPageDTO.setTotalElements(bookingHistorys.getTotalElements());
		return ResponseEntity.ok(bookingHistoryPageDTO);
	}

	public List<BookingHistoryDTO> convertBookingHistorysToBookingHistoryDTOs(List<BookingHistory> bookingHistorys, BookingHistoryConvertCriteriaDTO convertCriteria) {
		
		List<BookingHistoryDTO> bookingHistoryDTOs = new ArrayList<BookingHistoryDTO>();
		
		for (BookingHistory bookingHistory : bookingHistorys) {
			bookingHistoryDTOs.add(convertBookingHistoryToBookingHistoryDTO(bookingHistory,convertCriteria));
		}
		
		return bookingHistoryDTOs;

	}
	
	public BookingHistoryDTO convertBookingHistoryToBookingHistoryDTO(BookingHistory bookingHistory, BookingHistoryConvertCriteriaDTO convertCriteria) {
		
		BookingHistoryDTO bookingHistoryDTO = new BookingHistoryDTO();
		
		bookingHistoryDTO.setBookingHistoryId(bookingHistory.getBookingHistoryId());

	

		
		return bookingHistoryDTO;
	}

	public ResultDTO updateBookingHistory(BookingHistoryDTO bookingHistoryDTO, RequestDTO requestDTO) {
		
		BookingHistory bookingHistory = bookingHistoryDao.getById(bookingHistoryDTO.getBookingHistoryId());

		bookingHistory.setBookingHistoryId(ControllerUtils.setValue(bookingHistory.getBookingHistoryId(), bookingHistoryDTO.getBookingHistoryId()));



        bookingHistory = bookingHistoryDao.save(bookingHistory);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public BookingHistoryDTO getBookingHistoryDTOById(Integer bookingHistoryId) {
	
		BookingHistory bookingHistory = bookingHistoryDao.getById(bookingHistoryId);
			
		
		BookingHistoryConvertCriteriaDTO convertCriteria = new BookingHistoryConvertCriteriaDTO();
		return(this.convertBookingHistoryToBookingHistoryDTO(bookingHistory,convertCriteria));
	}







}
