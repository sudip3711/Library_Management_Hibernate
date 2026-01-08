package Model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@ToString(exclude = "issueRecord")
public class Book {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;
    private String title;
    private String author;
    @Column(unique = true)
    private String isbn;
    private Boolean available;

    @ManyToOne
    @JoinColumn
    private IssueRecord issueRecords;


}
