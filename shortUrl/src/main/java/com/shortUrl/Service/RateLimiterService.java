package com.shortUrl.Service;

import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RateLimiterService {

	private final RedisTemplate<String, String> redisTemplate;
	
	private static final int LIMIT = 5;
	private static final int WINDOW = 10;  //seconds
	
	public boolean isAllowed(String key) {
		
		String value = redisTemplate.opsForValue().get(key);
		
		int count = (value ==null) ? 0 :Integer.parseInt(value);
		
		if(count >=LIMIT) {
			return false;
		}
		
		redisTemplate.opsForValue().set(key, String.valueOf(count+1),WINDOW,TimeUnit.SECONDS);
		
		return true;
	}

}
