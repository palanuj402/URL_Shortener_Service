package com.shortUrl.Service;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.shortUrl.Entity.UrlMapping;
import com.shortUrl.Repository.UrlRepo;
import com.shortUrl.config.RedisConfig;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UrlService {

	
	private final UrlRepo urlRepo;
	
	private final RedisTemplate<String, String> redisTemplate;
	
	public String generateShortCode() {
	    return UUID.randomUUID().toString().substring(0, 6);
	}
	
	public String createShortUrl(String longUrl) {
	    String shortCode = generateShortCode();

	    UrlMapping mapping = new UrlMapping();
	    mapping.setLongUrl(longUrl);
	    mapping.setShortCode(shortCode);

	    urlRepo.save(mapping);

	    return "http://localhost:8080/" + shortCode;
	}

	public String getLongUrl(String shortCode) {

//		1. Check Redis
		String cachedUrl = redisTemplate.opsForValue().get(shortCode);
		 System.out.println("Cache value: " + cachedUrl);
		
		if(cachedUrl!=null) {
			System.out.println("Frpm Redis");
		}
	    
		//2. Fetch from DB
		UrlMapping mapping = urlRepo.findByShortCode(shortCode)
	            .orElseThrow(() -> new RuntimeException("Short URL not found"));

		String longUrl = mapping.getLongUrl();
		System.out.println("Frpm DB");
		
		//3. Save to reddis with TTL 
		redisTemplate.opsForValue().set(shortCode, longUrl,10,TimeUnit.MINUTES);
	    
		return longUrl;
	}
}
