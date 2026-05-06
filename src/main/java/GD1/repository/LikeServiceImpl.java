package GD1.repository;

import GD1.entity.Post;
import GD1.entity.Account;
import GD1.entity.Like;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional   
public class LikeServiceImpl implements LikeService {

    @Autowired
    private LikeRepository likeRepo;

    @Override
    public long countByPost(Post post) {
        return likeRepo.countByPost(post);
    }

    @Override
    public boolean hasLiked(Post post, Account account) {
        if (account == null) return false;
        return likeRepo.existsByPostAndAccount(post, account);
    }

    @Override
    public void toggleLike(Post post, Account account) {
        if (account == null) return;

        if (likeRepo.existsByPostAndAccount(post, account)) {
            likeRepo.deleteByPostAndAccount(post, account);
        } else {
            Like like = new Like();
            like.setPost(post);
            like.setAccount(account);
            likeRepo.save(like);
        }
    }
}