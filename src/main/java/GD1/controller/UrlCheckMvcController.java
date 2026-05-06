package GD1.controller;

import GD1.service.UrlCheckService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UrlCheckMvcController {

    private final UrlCheckService urlCheckService;

    public UrlCheckMvcController(UrlCheckService urlCheckService) {
        this.urlCheckService = urlCheckService;
    }

    // Hiển thị form ban đầu
    @GetMapping("/check-link")
    public String showForm() {
        return "check-link";
    }

    // Xử lý form khi submit
    @PostMapping("/check-link")
    public String checkLink(@RequestParam String url, Model model) {
        String result = urlCheckService.checkUrl(url);
        model.addAttribute("result", result);
        return "check-link";
    }
}
