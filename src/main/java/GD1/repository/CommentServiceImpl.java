package GD1.repository;

import GD1.entity.Comment;
import GD1.entity.Post;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository commentRepo;

    @Override
    public List<Comment> findByPost(Post post) {
        return commentRepo.findByPostOrderByCreatedAtDesc(post); // Sắp xếp mới nhất trước
    }

    @Override
    public Comment save(Comment comment) {
        // Giả sử bạn truyền user từ controller
        // Nếu không, lấy từ session trong controller rồi set
        comment.setCreatedAt(new Date());
        return commentRepo.save(comment);
    }
}