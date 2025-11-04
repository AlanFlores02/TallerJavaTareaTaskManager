package com.hitss.springboot.task_manager.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;

import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.hitss.springboot.task_manager.security.filter.JwtAuthenticationFilter;
import com.hitss.springboot.task_manager.security.filter.JwtValidationFilter;

@Configuration
@EnableMethodSecurity(prePostEnabled = true)
public class SpringSecurityConfig {

  @Autowired
  private AuthenticationConfiguration authenticationConfiguration;

  @Bean
  AuthenticationManager authenticationManager() throws Exception{
    return authenticationConfiguration.getAuthenticationManager();
  }

  @Bean
  PasswordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
  }

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
    return http.authorizeHttpRequests((auth) -> auth
      .requestMatchers("/users", "/users/**", "/users/register", "/swagger-ui/**", "/v3/api-docs/**").permitAll()
      .requestMatchers(HttpMethod.GET, "/tasks", "tasks/**").hasRole("USER")
      .requestMatchers(HttpMethod.POST, "/tasks", "tasks/**").hasRole("USER")
      .requestMatchers(HttpMethod.PUT, "/tasks/**").hasRole("ADMIN")
      .requestMatchers(HttpMethod.DELETE, "/tasks/**").hasRole("ADMIN")
      .anyRequest().authenticated())
      .addFilter(new JwtAuthenticationFilter(authenticationManager()))
      .addFilter(new JwtValidationFilter(authenticationManager()))
      .csrf(conf -> conf.disable())
      .sessionManagement(management -> management
      .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
      .build();
  }
}
