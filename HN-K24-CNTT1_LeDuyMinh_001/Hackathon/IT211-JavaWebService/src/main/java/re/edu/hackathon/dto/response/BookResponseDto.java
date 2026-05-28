package re.edu.hackathon.dto.response;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookResponseDto {
    private String id;
    private String author;
    private String title;
    private BigDecimal salePrice;
    private String is_deleted;
    private String status;
}
