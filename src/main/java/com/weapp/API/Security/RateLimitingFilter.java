package com.weapp.API.Security;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import io.github.bucket4j.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class RateLimitingFilter extends OncePerRequestFilter {

  private final Map<String, Bucket> cache = new ConcurrentHashMap<>();

  private Bucket createNewBucket(){
    return Bucket.builder()
      .addLimit(limit -> limit
          .capacity(3)                             // Maximum capacity of the bucket
          .refillIntervally(3, Duration.ofSeconds(10)) // Refill 20 tokens exactly every 1 minute
      )
      .build();
  }

  @Override
  protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException{
    String ipAddress = request.getRemoteAddr();
    Bucket bucket = cache.computeIfAbsent(ipAddress, k->createNewBucket());

    if(bucket.tryConsume(1)){
      filterChain.doFilter(request, response);
    }else{
      response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
      response.setContentType("application/json");
      response.getWriter().write("{\"error\": \"Too many requests. Please try again later.\"}");
    }

  }
  
}
