package GD1.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import GD1.entity.Post;
import GD1.repository.PostRepository;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    PostRepository postRepo;

    @Override
    public List<Post> findAll() {
        return postRepo.findAll();
    }

//    @Override
//    public List<Post> searchByKeyword(String keyword) {
//        return postRepo.findByTitleContaining(keyword);
//    }
    @Override
	public List<Post> searchByKeyword(String keyword) {
		if (keyword == null || keyword.trim().isEmpty()) {
			return postRepo.findAll();
		}
		return postRepo.findByTitleContaining(keyword);
	}

    @Override
    public List<Post> top3Newest() {
        return postRepo.findTop3Newest();
    }

    @Override
    public List<Post> top3Views() {
        return postRepo.findTop3Views();
    }
    
    @Override
    public Page<Post> findAll(Pageable pageable) {
        return postRepo.findAll(pageable);
    }
    
    /* Sửa 3 cái cuối */
	@Override
	public Post getById(Integer id) {
	    // Gọi đúng tên biến postRepo đã khai báo ở trên
	    return postRepo.findById(id).orElse(null); 
	}
	
	@Override
    public void save(Post post) {
        postRepo.save(post);
    }

	@Override
	public void delete(Integer id) {
	    postRepo.deleteById(id); // Xóa bài viết khỏi Database
	}

	@Override
    public Post findById(Integer id) {
        return postRepo.findById(id).orElse(null);
    }

	@Override
    public void increaseViews(Integer id) {
        Post post = findById(id);
        if (post != null) {
            post.setViews(post.getViews() + 1);
            postRepo.save(post);
        }
    }

	@Override
    public List<Post> findRelated(Integer id, String keyword) {
        return postRepo.findRelatedByKeyword(keyword, id);  // Lấy top 3 sau ở controller
    }
    
	
}