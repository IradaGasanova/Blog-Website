package com.example.demo;

import com.example.demo.model.Post;
import com.example.demo.repository.PostRepository;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class BlogController {

    private final PostRepository postRepository;

    public BlogController(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    // 1. ANA SAYFA: Spor salonu bloglarının listelendiği ana ekranı açar
    @GetMapping("/")
    @Cacheable(value = "postsCache")
    public String index(Model model) {
        model.addAttribute("posts", postRepository.findAll());
        return "index"; // index.html sayfasına yönlendirir
    }

    // 2. HAKKIMIZDA: FitZone hakkında bilgi veren sayfayı açar
    @GetMapping("/about")
    public String aboutPage() {
        return "about"; // about.html sayfasına yönlendirir
    }

    // 3. İLETİŞİM: Adres ve e-posta bilgilerini gösteren sayfayı açar
    @GetMapping("/contact")
    public String contactPage() {
        return "contact"; // contact.html sayfasına yönlendirir
    }

    // 4. API ENDPOINT: Hocanın istediği ham verileri (JSON) listeler
    @GetMapping("/api/posts")
    @ResponseBody
    public List<Post> getAllPostsApi() {
        return postRepository.findAll();
    }

    // 5. YENİ FORMDAN GELEN VERİ KAYDI: Eğitmen panelinden gönderilen yeni antrenmanları kaydeder
    @PostMapping("/api/posts/create")
    @CacheEvict(value = "postsCache", allEntries = true) // Yeni yazı gelince önbelleği temizler
    public String createPost(@RequestParam("title") String title,
                             @RequestParam("content") String content) {

        // Formdan gelen başlık ve içeriği alıp yeni bir blog yazısı oluşturuyoruz
        Post newPost = new Post();
        newPost.setTitle(title);
        newPost.setContent(content);

        // Veri tabanına kaydediyoruz
        postRepository.save(newPost);

        // İşlem bitince kullanıcıyı beyaz bir ekrana atmıyor, otomatik olarak ana sayfaya geri döndürüyor!
        return "redirect:/";
    }
}