package com.gymtracker.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(
                        authz ->
                                authz
                                        .requestMatchers("/api/**", "/public/**", "/swagger-ui/**", "/swagger-ui.html", "/h2-console/**")
                                        .permitAll()
                                        .anyRequest()
                                        .authenticated())
                //        .httpBasic(Customizer.withDefaults()) // Enables Basic Auth
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers("/h2-console/**")
                )
                .headers(headers -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin
                        )
                )
                .oauth2Login(oauth2 -> oauth2
                        .successHandler((request, response, authentication) -> {
                            response.sendRedirect("/api/user/profile");
                        }))
                .cors(cors -> cors.disable())
                .csrf(csrf -> csrf.disable()); // Disable CSRF for non-browser APIs

        return http.build();
    }

    /**
     * withDefaultPasswordEncoder() is for testing only — for production, use a secure encoder (e.g.
     * BCryptPasswordEncoder)
     *
     * @return
     */
    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                User.withDefaultPasswordEncoder()
                        .username("admin")
                        .password("admin123")
                        .roles("USER")
                        .build());
    }
}