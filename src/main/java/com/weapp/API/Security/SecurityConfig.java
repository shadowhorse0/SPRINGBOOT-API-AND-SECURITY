package com.weapp.API.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

  private final JwtAuthenticationFilter jwtAuthFilter;
  private final RateLimitingFilter rateLimitFilter;

  public SecurityConfig(
    JwtAuthenticationFilter jwtAuthFilter,
    RateLimitingFilter rateLimitFilter
  ) {
    this.jwtAuthFilter = jwtAuthFilter;
    this.rateLimitFilter = rateLimitFilter;
  }

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http)
    throws Exception {
    http
      .csrf(csrf -> csrf.disable())
      .authorizeHttpRequests(auth ->
        auth
          .requestMatchers("/api/v1/users/auth/**").permitAll()
          .requestMatchers(org.springframework.http.HttpMethod.POST,"/api/v1/users").hasRole("ADMIN")
          .anyRequest()
          .authenticated()
      )
      .sessionManagement(session ->
        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
      )
      .addFilterBefore(
        rateLimitFilter,
        UsernamePasswordAuthenticationFilter.class
      )
      .addFilterAfter(jwtAuthFilter, RateLimitingFilter.class);

    return http.build();
  }
}
