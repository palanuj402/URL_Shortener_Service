package com.shortUrl.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.shortUrl.Entity.UrlMapping;

@Repository
public interface UrlRepo extends JpaRepository<UrlMapping, Long> {

    Optional<UrlMapping> findByShortCode(String shortCode);  // ✅ FIXED
}