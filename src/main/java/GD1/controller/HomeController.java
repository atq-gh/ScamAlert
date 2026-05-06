package GD1.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.data.domain.*;
import org.springframework.data.domain.Sort.Direction;

import GD1.entity.Post;
import GD1.repository.PostService;
import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    @Autowired
    PostService postService;

    // ===== TRANG CHỦ =====
    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        Pageable latestPageable = PageRequest.of(
                0, 6, Sort.by(Direction.DESC, "createdAt"));
        List<Post> latestPosts =
                postService.findAll(latestPageable).getContent();

        Pageable popularPageable = PageRequest.of(
                0, 4, Sort.by(Direction.DESC, "views"));
        List<Post> popularPosts =
                postService.findAll(popularPageable).getContent();

        List<Post> recentPosts =
                (List<Post>) session.getAttribute("recentPosts");

        model.addAttribute("posts", latestPosts);
        model.addAttribute("popularPosts", popularPosts);
//        model.addAttribute("recentPosts", recentPosts);

        return "pages/index";
    }

    // ===== TRANG TIN TỨC =====
    @GetMapping("/tin-tuc")
    public String paginate(Model model,
                           @RequestParam("p") Optional<Integer> p,
                           HttpSession session) {

        Pageable pageable = PageRequest.of(
                p.orElse(0),
                5,
                Sort.by("createdAt").descending()
        );

        Page<Post> page = postService.findAll(pageable);

        List<Post> recentPosts =
                (List<Post>) session.getAttribute("recentPosts");

        model.addAttribute("page", page);
        model.addAttribute("posts", page.getContent());
//        model.addAttribute("recentPosts", recentPosts);

        return "pages/content-page";
    }
}
