package GD1.repository;

import GD1.entity.Comment;
import GD1.entity.Post;

import java.util.List;

public interface CommentService {
    List<Comment> findByPost(Post post);
    Comment save(Comment comment);
}