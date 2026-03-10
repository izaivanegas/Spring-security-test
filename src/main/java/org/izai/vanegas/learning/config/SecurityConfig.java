package org.izai.vanegas.learning.config;

import org.izai.vanegas.learning.repository.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

  @Bean
  UserDetailsService userService(UserRepository repo) {
    return username -> repo.findByUsername(username).asUser();
  }

 @Bean
SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
  http
    .authorizeHttpRequests(auth -> auth
        .requestMatchers("/login", "/h2-console/**", "/resources/**", "/static/**", "/css/**", "/js/**").permitAll()
        .requestMatchers("/", "/search").authenticated()
        .requestMatchers(HttpMethod.GET, "/api/**").authenticated()
        .requestMatchers(HttpMethod.POST, "/new-video", "/api/**").hasRole("ADMIN")
        .anyRequest().authenticated())
    .formLogin(Customizer.withDefaults())
    .httpBasic(Customizer.withDefaults())
    .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
    .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));
    return http.build();
}
}
