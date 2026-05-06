package GD1.controller;

import java.util.Date;
import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import GD1.entity.Post;
import GD1.entity.Account;
import GD1.entity.Comment;
import GD1.repository.PostService;
import GD1.repository.AccountService;
import GD1.repository.CommentService;
import GD1.repository.LikeService;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/post")
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private CommentService commentService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private LikeService likeService;

    // =================== DANH SÁCH ===================
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("posts", postService.findAll());
        return "post/search";
    }

    @GetMapping("/search")
    public String search(
            @RequestParam(value = "keyword", required = false) String keyword,
            Model model) {

        model.addAttribute("posts", postService.searchByKeyword(keyword));
        model.addAttribute("keyword", keyword);
        return "post/search";
    }

    @GetMapping("/top-new")
    public String topNew(Model model) {
        model.addAttribute("posts", postService.top3Newest());
        return "post/search";
    }

    @GetMapping("/top-view")
    public String topView(Model model) {
        model.addAttribute("posts", postService.top3Views());
        return "post/search";
    }

    // =================== CHI TIẾT + SESSION ===================
    @GetMapping("/{id}")
    public String detail(@PathVariable("id") Integer id,
                         Model model,
                         HttpSession session) {

        Post post = postService.findById(id);
        if (post == null) {
            return "redirect:/post/index";
        }

        // ===== TĂNG VIEW =====
        post.setViews(post.getViews() + 1);
        postService.save(post);

        // ===== SESSION: BÀI VIẾT ĐÃ ĐỌC =====
        List<Post> recentPosts =
                (List<Post>) session.getAttribute("recentPosts");

        if (recentPosts == null) {
            recentPosts = new ArrayList<>();
        }

        // tránh trùng
        recentPosts.removeIf(p -> p.getId().equals(post.getId()));

        // thêm lên đầu
        recentPosts.add(0, post);

        // giới hạn 5 bài
        if (recentPosts.size() > 5) {
            recentPosts = recentPosts.subList(0, 5);
        }

        session.setAttribute("recentPosts", recentPosts);
        // ===== END SESSION =====

        Account loggedInUser = (Account) session.getAttribute("user");

        List<Comment> comments = commentService.findByPost(post);
        long likeCount = likeService.countByPost(post);
        boolean hasLiked = loggedInUser != null
                && likeService.hasLiked(post, loggedInUser);

        model.addAttribute("post", post);
        model.addAttribute("comments", comments);
        model.addAttribute("currentUser", loggedInUser);
        model.addAttribute("likeCount", likeCount);
        model.addAttribute("hasLiked", hasLiked);
        model.addAttribute("relatedPosts", postService.top3Views());
        model.addAttribute("recentPosts", recentPosts);

        return "post/detail";
    }

    // =================== COMMENT ===================
    @PostMapping("/{id}/comment")
    public String addComment(@PathVariable("id") Integer id,
                             @RequestParam("content") String content,
                             HttpSession session) {

        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        if (content == null || content.trim().isEmpty()) {
            return "redirect:/post/" + id;
        }

        Post post = postService.findById(id);
        if (post == null) {
            return "redirect:/post/index";
        }

        Comment comment = new Comment();
        comment.setContent(content.trim());
        comment.setPost(post);
        comment.setAccount(user);
        comment.setCreatedAt(new Date());

        commentService.save(comment);

        return "redirect:/post/" + id;
    }

    // =================== LIKE ===================
    @PostMapping("/{id}/like")
    public String toggleLike(@PathVariable("id") Integer id,
                             HttpSession session) {

        Account user = (Account) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        Post post = postService.findById(id);
        if (post == null) {
            return "redirect:/post/index";
        }

        likeService.toggleLike(post, user);

        return "redirect:/post/" + id;
    }
}
