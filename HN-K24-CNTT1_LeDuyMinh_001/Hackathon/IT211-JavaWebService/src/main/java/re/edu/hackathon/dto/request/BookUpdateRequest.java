package re.edu.hackathon.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class BookUpdateRequest {
    @NotBlank(message = "Tên sản phẩm là bắt buộc")
    private String name;

    @NotBlank(message = "Cần có chi tiết sản phẩm")
    private String detail;

    @NotBlank(message = "Mã hàng đã bị xoá")
    private String is_deleted;

    @NotNull(message = "Giá bán là bắt buộc")
    @DecimalMin(value = "0.0", inclusive = false, message = "Giá bán phải lớn hơn 0")
    private BigDecimal salePrice;

    @NotBlank(message = "Trạng thái là bắt buộc")
    private String status;

    public String getAuthor() {
        return null;
    }

    public Object getId() {
        return null;
    }

    public String getTitle() {
        return null;
    }
}
