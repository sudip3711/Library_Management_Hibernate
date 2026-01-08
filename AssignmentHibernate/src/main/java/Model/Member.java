package Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@NoArgsConstructor
public class Member {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    @Column(insertable = false)
    private long id;
    @Setter
    private String name;
    @Setter
    private String email;
    @Setter
    private String phone;
    @Setter
    private double fineAmount=0.0;


    @Setter
    @OneToMany(mappedBy = "member")
    private List<IssueRecord> issueRecords;

}
