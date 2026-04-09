package com.sbms.filter;
import java.util.List;
import java.util.Set;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
public class MyAppFilter implements GlobalFilter{

 

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		 // 1. Get the secret code from incoming headers
       ServerHttpRequest request = exchange.getRequest();
       Flux<DataBuffer> body = request.getBody();
       System.out.println(body);
       HttpHeaders headers = request.getHeaders();
       Set<String> keySet = headers.keySet();
       
       for(String key:keySet) {
    	   System.out.println(headers.keySet()+" :: "+headers.values());
       }
       
//       if(!keySet.contains("Secret")) {
//    	    throw new RuntimeException("Invalid Request");
//       }
//       
//       List<String> list = headers.get("Secret");
//       if(!list.get(0).equals("Nag@123")) {
//    	   throw new RuntimeException("Invalid Exception");
//       }

        return chain.filter(exchange);
	}
}
