package movies.service.inventory.config;

import movies.service.inventory.security.JwtFilter;
import movies.service.inventory.security.JwtUtil;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.*;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtUtil util;

    public SecurityConfig(JwtUtil util) {
        this.util = util;
    }

    @Bean
    public SecurityFilterChain filter(HttpSecurity http) throws Exception {

        http.csrf(csrf -> csrf.disable());

        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/auth/**").permitAll()
                .anyRequest().authenticated()
        );

        http.addFilterBefore(
                new JwtFilter(util),
                UsernamePasswordAuthenticationFilter.class
        );

        return http.build();
    }
}