package com.kartbayair8888.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class MessageThreadPageDTO {

	private Integer page = 0;
	private Long totalElements = 0L;

	private List<MessageThreadDTO> messageThreads;
}





