package vn.tutien.tutienserver.player;

import jakarta.validation.constraints.NotBlank;

public record CreatePlayerRequest(
        @NotBlank(message = "username không được để trống")
        String username,

        @NotBlank(message = "characterName không được để trống")
        String characterName
) {
}