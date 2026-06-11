package com.example.demo;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;
import jakarta.validation.Valid;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class BlogController {

    private final PostRepository postRepository;
    private final MessageSource messageSource;

    public BlogController(PostRepository postRepository, MessageSource messageSource) {
        this.postRepository = postRepository;
        this.messageSource = messageSource;
    }

    @GetMapping("/")
    @ResponseBody
    public String index(Model model) {
        java.util.Locale currentLocale = LocaleContextHolder.getLocale();
        String welcome = messageSource.getMessage("welcome.message", null, currentLocale);
        String title = messageSource.getMessage("project.title", null, currentLocale);

        return "<h1>" + title + "</h1>" +
                "<p>" + welcome + "</p>" +
                "<hr>" +
                "<p>Dil değiştirmek için aşağıdaki linklere tıklayabilirsiniz:</p>" +
                "<a href='/?lang=tr'>Türkçe Yap</a> | <a href='/?lang=en'>İngilizce Yap</a>" +
                "<br><br><a href='/api/posts'>REST API Verilerini Gör (Ders 6)</a>";
    }

    @GetMapping("/api/posts")
    @ResponseBody
    public List<Post> getAllPostsApi() {
        return postRepository.findAll();
    }

    /**
     * DERS 10: Veri Doğrulama (Validation) Metodu
     * Dışarıdan yeni bir blog yazısı eklemek istendiğinde çalışır.
     * @Valid komutu yukarıda Post sınıfına yazdığımız kuralları denetler.
     */
    @PostMapping("/api/posts")
    @ResponseBody
    public String createPost(@Valid @RequestBody Post post, BindingResult result) {
        // Eğer kurallara uymayan bir durum varsa (örneğin başlık boşsa)
        if (result.hasErrors()) {
            // İlk bulduğu hatanın mesajını ekrana döndürür
            return "Veri Doğrulama Hatası: " + result.getFieldError().getDefaultMessage();
        }

        // Veri kurallara uygunsa veritabanına kaydet
        postRepository.save(post);
        return "Blog yazısı başarıyla veritabanına kaydedildi!";
    }
}