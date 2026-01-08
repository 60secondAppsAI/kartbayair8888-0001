package com.kartbayair8888.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Date;
import java.util.List;
import java.sql.Timestamp;
import java.time.Year;
import jakarta.persistence.Transient;



@Entity
@Table(name="calendar_events")
@Getter @Setter @NoArgsConstructor
public class CalendarEvent {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  	@Column(name="calendar_event_id")
	private Integer calendarEventId;
    
  	@Column(name="event_date")
	private Date eventDate;
    
  	@Column(name="event_type")
	private String eventType;
    
	




}
