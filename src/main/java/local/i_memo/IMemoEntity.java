package local.i_memo;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "i_memos")
@Setter
@Getter
@NoArgsConstructor
@EqualsAndHashCode
public class IMemoEntity {
    @Id
    @SequenceGenerator(name = "i_memo_num_seq", sequenceName = "i_memo_num_seq", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "i_memo_num_seq")
    private Integer num;
    private String body;
    private Date dueDate;
    @Transient
    private String offsetStatus;
    private String done;
}
