package GD1.repository;

import GD1.entity.Post;
import GD1.entity.Account;

public interface LikeService {
    long countByPost(Post post);
    boolean hasLiked(Post post, Account account);
    void toggleLike(Post post, Account account);
}