package com.example.demo;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableCaching
@EnableScheduling
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // Proje ilk çalıştığında veritabanına örnek veriler ekleyen sihirli metot
    @Bean
    public CommandLineRunner dataLoader(PostRepository postRepository) {
        return args -> {
            // Eğer veritabanı bossa örnek iki yazı ekle
            if (postRepository.count() == 0) {
                postRepository.save(new Post("İlk Blog Yazım", "Merhaba, bu benim veritabanından gelen ilk yazım!"));
                postRepository.save(new Post("Spring Boot Harika", "Ders konularını adım adım projeme ekliyorum."));
            }
        };
    }
}