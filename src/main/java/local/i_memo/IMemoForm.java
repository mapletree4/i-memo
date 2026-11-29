package local.i_memo;

import java.util.Date;

import org.hibernate.validator.constraints.Length;
import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class IMemoForm {
    private Integer num;
    @Length(min = 1, max = 4096, message = "{min}文字以上{max}文字以下で設定して下さい")
    private String body;
    @NotNull(message = "入力必須です")
    @DateTimeFormat(pattern = "yyyy/MM/dd")
    private Date dueDate;
    private String offsetStatus;
    private String done;
}
