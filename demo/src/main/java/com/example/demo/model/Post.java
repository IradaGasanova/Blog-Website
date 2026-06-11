package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // KURAL 1: Başlık alanı boş bırakılamaz (NotBlank)
    // KURAL 2: Başlık en az 3, en fazla 50 karakter olmalıdır
    @NotBlank(message = "Başlık alanı boş bırakılamaz!")
    @Size(min = 3, max = 50, message = "Başlık en az 3, en fazla 50 karakter olmalıdır!")
    private String title;

    // KURAL 3: İçerik alanı boş bırakılamaz
    @NotBlank(message = "İçerik alanı boş bırakılamaz!")
    private String content;

    // Boş Constructor
    public Post() {
    }

    // Constructor
    public Post(String title, String content) {
        this.title = title;
        this.content = content;
    }

    // --- Getter ve Setter Metotları ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}