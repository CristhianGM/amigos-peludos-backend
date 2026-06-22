package com.cibertec.amigos_peludos.config;

import com.cibertec.amigos_peludos.security.JwtAuthenticationFilter;
import java.util.Arrays;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final JwtAuthenticationFilter jwtAuthenticationFilter;

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        .cors(cors -> cors.configurationSource(corsConfigurationSource()))
        .csrf(AbstractHttpConfigurer::disable)
        .authorizeHttpRequests(authz -> authz
            .requestMatchers("/auth/register", "/auth/login").permitAll()
            .requestMatchers("/h2-console/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/mascota/disponibles").permitAll()
            .requestMatchers(HttpMethod.GET, "/mascota", "/mascota/**").permitAll()
            .requestMatchers(HttpMethod.GET, "/veterinario", "/veterinario/**").permitAll()
            .requestMatchers(HttpMethod.POST, "/adopcion").permitAll()
            .requestMatchers(HttpMethod.GET, "/adopcion/mis-solicitudes").hasRole("ADOPTANTE")
            .requestMatchers("/usuarios/**").hasRole("ADMIN")
            .requestMatchers("/reportes/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers(HttpMethod.POST, "/mascota", "/mascota/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers(HttpMethod.PUT, "/mascota/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers(HttpMethod.DELETE, "/mascota/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers("/dueno/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers("/adopcion/**").hasAnyRole("ADMIN", "RESCATISTA")
            .requestMatchers("/veterinario/**").hasAnyRole("ADMIN", "RESCATISTA")
            .anyRequest().authenticated()
        )
        .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
        .sessionManagement(sess -> sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

    return http.build();
  }

  @Bean
  public CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration configuration = new CorsConfiguration();
    configuration.setAllowedOriginPatterns(Arrays.asList("*"));
    configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS"));
    configuration.setAllowedHeaders(Arrays.asList("*"));
    configuration.setAllowCredentials(true);

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/**", configuration);
    return source;
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }

  @Bean
  public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
    return authenticationConfiguration.getAuthenticationManager();
  }
}
