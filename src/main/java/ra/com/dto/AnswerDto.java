package ra.com.dto;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ra.com.model.Question;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class AnswerDto {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @NotBlank(message = "vui long khong de trong")
    private String content;
    private Boolean isCorrect;
}
