package com.shortUrl.rateLimiter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TokenBucket {

	private int token;
	private long lastRefillTime;
}
