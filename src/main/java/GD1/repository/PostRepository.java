package GD1.repository;

import java.util.List;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import GD1.entity.Post;


public interface PostRepository extends JpaRepository<Post, Integer> {

    // 🔍 Tìm bài theo tiêu đề
    List<Post> findByTitleContaining(String keyword);

    // 🆕 Top 3 bài mới nhất
    @Query(value = "SELECT TOP 3 * FROM Posts ORDER BY created_at DESC", nativeQuery = true)
    List<Post> findTop3Newest();

    // 👀 Top 3 bài nhiều view
    @Query(value = "SELECT TOP 3 * FROM Posts ORDER BY views DESC", nativeQuery = true)
    List<Post> findTop3Views();
    
 // Related posts: tìm bài có title chứa keyword tương tự (trừ chính nó)
    @Query("SELECT p FROM Post p WHERE p.title LIKE %:keyword% AND p.id != :id ORDER BY p.createdAt DESC")
    List<Post> findRelatedByKeyword(@Param("keyword") String keyword, @Param("id") Integer id);
    
}