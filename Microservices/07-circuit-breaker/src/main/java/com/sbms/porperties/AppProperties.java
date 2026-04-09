package com.sbms.porperties;

import java.util.HashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Data;


@Component
@ConfigurationProperties(prefix = "message")
public class AppProperties {
    
    // This name MUST match the prefix 'message' to load children (order, data, etc.)
    private Map<String, String> messages = new HashMap<>(); 
    
    public Map<String,String> getMessages(){
    	
    	return messages;
    }
    public void setMessages(Map<String,String> messages) {
    	this.messages=messages;
    }
}
