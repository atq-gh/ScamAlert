package GD1.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import GD1.entity.Post;
import java.util.Optional;
public interface PostService {

    List<Post> findAll();

    List<Post> searchByKeyword(String keyword);

    List<Post> top3Newest();

    List<Post> top3Views();
    Page<Post> findAll(Pageable pageable);
    
    void save(Post post);       
    void delete(Integer id);      
    Post getById(Integer id);
    
    Post findById(Integer id);
    void increaseViews(Integer id);
    List<Post> findRelated(Integer id, String keyword);  // keyword có thể lấy từ title của post
  
}
