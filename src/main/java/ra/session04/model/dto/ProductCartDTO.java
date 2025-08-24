package ra.session04.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductCartDTO {
    private long productId;
    private int quantity;
}
