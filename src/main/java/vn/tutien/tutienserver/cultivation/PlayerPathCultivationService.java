package vn.tutien.tutienserver.cultivation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PlayerPathCultivationService {

    private final PlayerPathCultivationRepository repository;

    public PlayerPathCultivation startCultivation(Long playerId, Byte pathId) {
        PlayerPathCultivationId id = new PlayerPathCultivationId(playerId, pathId);

        PlayerPathCultivation cultivation = repository.findById(id)
                .orElseGet(() -> {
                    PlayerPathCultivation newRecord = new PlayerPathCultivation();
                    newRecord.setId(id);
                    return newRecord;
                });

        cultivation.setIsActive(true);
        cultivation.setLastCultivateAt(LocalDateTime.now());

        return repository.save(cultivation);
    }
}