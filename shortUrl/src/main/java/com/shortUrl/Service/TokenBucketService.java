package com.shortUrl.Service;

import java.time.Instant;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.shortUrl.rateLimiter.TokenBucket;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TokenBucketService {

	private final RedisTemplate<String, String> redisTemplate;
	
	private static final int CAPACITY = 5;
	private static final int REFILL_RATE = 1;      //tokens
	private static final int REFILL_INTERVAL = 2;	//seconds
	
	public boolean allowRequest(String key) {
		
		TokenBucket bucket = (TokenBucket)redisTemplate.opsForValue().get(key);
		
		long now = Instant.now().getEpochSecond();
		
		if(bucket == null) {
			bucket = new TokenBucket(CAPACITY, now);
		}
		
		//refill logic
		long timePassed = now - bucket.getLastRefillTime();
		int tokensToAdd = (int)(timePassed/REFILL_INTERVAL)*REFILL_RATE;
		
		if(tokensToAdd > 0) {
			int newTokens = Math.min(CAPACITY, bucket.getToken()+tokensToAdd);
			bucket.setToken(newTokens);
			bucket.setLastRefillTime(now);
		}
		
		//check token
		if(bucket.getToken()>0) {
			bucket.setToken(bucket.getToken()-1);
			redisTemplate.opsForValue().set(key, bucket);
			return true;
		}
				
		return false;
	}
	
	
}
