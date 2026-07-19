package org.example.traveljava.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FavoriteAddDTO {
    @NotNull(message = "用户ID不能为空")
    private Long userId;

    @NotNull(message = "景点ID不能为空")
    private Long spotId;
}
