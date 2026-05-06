package GD1.entity;

import java.util.Date;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "Posts")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, columnDefinition = "NVARCHAR(MAX)")
    private String content;

    private String image;

    private Integer views = 0;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt = new Date();

    @ManyToOne
    @JoinColumn(name = "account_id")
    private Account account;

    @Transient
    public String getSummary() {
        if (content == null) return "";

        // Xoá toàn bộ HTML tag
        String plain = content.replaceAll("<[^>]*>", "");

        return plain.length() > 200
                ? plain.substring(0, 200) + "..."
                : plain;
    }
}
