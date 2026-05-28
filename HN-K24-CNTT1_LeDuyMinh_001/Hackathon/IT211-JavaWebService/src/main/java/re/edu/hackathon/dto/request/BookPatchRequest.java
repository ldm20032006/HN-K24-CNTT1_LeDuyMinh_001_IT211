package re.edu.hackathon.dto.request;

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
public class BookPatchRequest {
    private String id;
    private String title;
    private String  author;
    private Double price;
    private String is_deleted;
    private String status;

    public BigDecimal getSalePrice() {
        return price != null ? BigDecimal.valueOf(price) : null;
    }
}
