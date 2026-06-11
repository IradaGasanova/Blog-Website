package com.example.demo.repository;

import com.example.demo.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Spring Boot'a bu sınıfın veritabanı işlemlerini yapacağını söyler
public interface PostRepository extends JpaRepository<Post, Long> {
    // JpaRepository sayesinde; kaydetme, silme, id ile bulma gibi tüm temel
    // veritabanı fonksiyonları arka planda otomatik olarak hazır hale gelir.
}