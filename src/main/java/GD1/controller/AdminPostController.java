package GD1.controller;

import GD1.entity.Account;
import GD1.entity.Post;
import GD1.repository.PostRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Date;

@Controller
@RequestMapping("/admin/post")
public class AdminPostController {

    @Autowired
    PostRepository postRepo;

    // Form tạo mới
    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("post", new Post());
        return "admin/post-create";
    }

    // Form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Integer id, Model model) {
        Post post = postRepo.findById(id).orElse(null);
        model.addAttribute("post", post);
        return "admin/post-create";
    }

    // Lưu bài viết
    @PostMapping("/save")
    public String save(@ModelAttribute("post") Post post,
                       HttpSession session) {

        Account user = (Account) session.getAttribute("user");

        if (post.getId() == null) {
            // BÀI MỚI
            post.setViews(0);
            post.setCreatedAt(new Date());
            post.setAccount(user);

            if (post.getImage() == null || post.getImage().isBlank()) {
                post.setImage("https://picsum.photos/600/400");
            }

        } else {
            // CẬP NHẬT
            Post old = postRepo.findById(post.getId()).orElse(null);
            if (old != null) {
                post.setAccount(old.getAccount());
                post.setCreatedAt(old.getCreatedAt());
                post.setViews(old.getViews());

                if (post.getImage() == null || post.getImage().isBlank()) {
                    post.setImage(old.getImage());
                }
            }
        }

        postRepo.save(post); // 🔥 LƯU THẲNG SQL
        return "redirect:/tin-tuc";
    }

    // Xóa bài viết
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id) {
        postRepo.deleteById(id);
        return "redirect:/tin-tuc";
    }
}
