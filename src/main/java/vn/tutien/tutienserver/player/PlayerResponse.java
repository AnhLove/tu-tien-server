package vn.tutien.tutienserver.player;

import java.time.LocalDateTime;

public record PlayerResponse(
        Long id,
        String username,
        String characterName,
        Integer reputation,
        Long currencyLow,
        Long currencyMid,
        Long currencyHigh,
        LocalDateTime createdAt
) {
    public static PlayerResponse fromEntity(Player player) {
        return new PlayerResponse(
                player.getId(),
                player.getUsername(),
                player.getCharacterName(),
                player.getReputation(),
                player.getCurrencyLow(),
                player.getCurrencyMid(),
                player.getCurrencyHigh(),
                player.getCreatedAt()
        );
    }
}