package vn.tutien.tutienserver.cultivation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class PlayerPathCultivationService {

    private final PlayerPathCultivationRepository repository;
    private final RealmConfigRepository realmConfigRepository;

    private static final long BASE_TU_VI_PER_SECOND = 1; // tạm, sẽ tinh chỉnh sau playtest (mục 9 TODO)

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

    public PlayerPathCultivation collectTuVi(Long playerId, Byte pathId) {
        PlayerPathCultivationId id = new PlayerPathCultivationId(playerId, pathId);
        PlayerPathCultivation cultivation = repository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Chưa bắt đầu tu luyện hệ này"));

        if (!cultivation.getIsActive()) {
            return cultivation;
        }

        long secondsElapsed = Duration.between(cultivation.getLastCultivateAt(), LocalDateTime.now()).getSeconds();

        long activePathCount = repository.countById_PlayerIdAndIsActiveTrue(playerId);
        double speedMultiplier = switch ((int) Math.min(activePathCount, 4)) {
            case 1 -> 1.0;
            case 2 -> 0.7;
            case 3 -> 0.5;
            default -> 0.35;
        };

        long tuViGained = (long) (secondsElapsed * BASE_TU_VI_PER_SECOND * speedMultiplier);
        cultivation.setCurrentTuVi(cultivation.getCurrentTuVi() + tuViGained);
        cultivation.setLastCultivateAt(LocalDateTime.now());

        applyLevelUpIfEligible(cultivation);

        return repository.save(cultivation);
    }

    private void applyLevelUpIfEligible(PlayerPathCultivation cultivation) {
        byte currentLevel = cultivation.getCurrentLevel();
        while (currentLevel < 15) {
            byte nextLevel = (byte) (currentLevel + 1);
            RealmConfig nextRealm = realmConfigRepository.findById(nextLevel)
                    .orElseThrow(() -> new IllegalStateException("Thiếu realm_config cho cấp " + nextLevel));

            if (cultivation.getCurrentTuVi() >= nextRealm.getTuViRequired()) {
                currentLevel = nextLevel;
            } else {
                break;
            }
        }
        cultivation.setCurrentLevel(currentLevel);
    }
}