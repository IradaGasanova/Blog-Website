package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration // Spring Boot'a bu sınıfın bir ayar/yapılandırma sınıfı olduğunu söyler
@EnableWebSecurity // Web güvenliğini bu sınıf üzerinden aktif hale getirir
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Kural: Sayfa erişim izinlerini belirliyoruz
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll() // Test veritabanı sayfasına herkes girebilsin
                        .anyRequest().authenticated() // Sitedeki diğer TÜM sayfalara sadece giriş yapanlar girebilsin
                )

                // 2. Kural: Eğer kullanıcı giriş yapmadıysa, otomatik olarak Spring Security'nin hazır form giriş sayfasına yönlendir
                .formLogin(withDefaults())

                // 3. Kural: H2 Veritabanı konsolunun tarayıcıda düzgün açılabilmesi için gereken özel güvenlik izinleri
                .csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()));

        return http.build();
    }
}