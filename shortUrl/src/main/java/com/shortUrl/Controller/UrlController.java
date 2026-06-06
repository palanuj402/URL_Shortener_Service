package com.shortUrl.Controller;

import java.net.URI;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.shortUrl.DTO.UrlRequest;
import com.shortUrl.DTO.UrlResponse;
import com.shortUrl.Entity.UrlMapping;
import com.shortUrl.Service.RateLimiterService;
import com.shortUrl.Service.UrlService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
//@RequiredArgsConstructor
public class UrlController {

	private final UrlService urlService;
	
	private final RateLimiterService rateLimiterService;
	
	public UrlController(UrlService urlService,RateLimiterService rateLimiterService) {
        this.urlService = urlService;
        this.rateLimiterService = rateLimiterService;
    }
	
	@PostMapping("/shorten")
	public UrlResponse shorten(@RequestBody UrlRequest request) {
		
		String shortUrl = urlService.createShortUrl(request.getLongUrl());
		
		UrlResponse urlResponse = new UrlResponse();
		urlResponse.setShortUrl(shortUrl);
		
	    return urlResponse;
	}
	
	// API to redirect to original URL
    @GetMapping("/{shortCode}")
    public ResponseEntity<?> redirect(@PathVariable String shortCode, HttpServletRequest httpServletRequest) {
    	
    	String userKey = httpServletRequest.getRemoteAddr();
    	
    	if(!rateLimiterService.isAllowed(userKey)) {
    		return ResponseEntity.status(429).body("Too many requests. Please trt again later");
    	}

        String longUrl = urlService.getLongUrl(shortCode);

        return ResponseEntity
                .status(HttpStatus.FOUND)   // 302 redirect
                .location(URI.create(longUrl))
                .build();
    }
}
