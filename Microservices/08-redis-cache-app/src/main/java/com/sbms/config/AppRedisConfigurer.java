package com.sbms.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.jedis.JedisClientConfiguration;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;

@Configuration
public class AppRedisConfigurer {
	// read redis data from yaml file
	@Value("${spring.data.redis.url}")
	private String url;
	
	@Value("${spring.data.redis.username}")
	private String username;
	
	@Value("${spring.data.redis.password}")
	private String pazzword;
	
	@Value("${spring.data.redis.port}")
	private String portNo;
	
	@Bean
	public JedisConnectionFactory jedisConnectionFactory() {
		
		int port = Integer.parseInt(portNo);
		// redis server config setup
		
				RedisStandaloneConfiguration redisServerConfig = 
						new RedisStandaloneConfiguration(url, port);
				
				redisServerConfig.setUsername(username);
				redisServerConfig.setPassword(pazzword);
				
		//redis client config set up
				JedisClientConfiguration redisClientConfig = JedisClientConfiguration.builder().build();
		
		return new JedisConnectionFactory(redisServerConfig, redisClientConfig);
	}
	

}
