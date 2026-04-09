package com.spring.rest.demo.vo;

import java.time.LocalDate;

import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.Data;

@Data
@XmlRootElement
public class ConsumerVo {
	
	private Integer cId;
	private String cName;
	private LocalDate mnfrDate;

}
    