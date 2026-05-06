package GD1.repository;

import GD1.entity.Like;
import GD1.entity.Post;
import GD1.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

public interface LikeRepository extends JpaRepository<Like, Integer> {

    long countByPost(Post post);

    boolean existsByPostAndAccount(Post post, Account account);

    @Modifying
    @Transactional
    void deleteByPostAndAccount(Post post, Account account);
}
