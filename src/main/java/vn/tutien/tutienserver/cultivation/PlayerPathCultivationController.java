package vn.tutien.tutienserver.cultivation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/players/{playerId}/cultivation")
@RequiredArgsConstructor
public class PlayerPathCultivationController {

    private final PlayerPathCultivationService playerPathCultivationService;

    @PostMapping("/{pathId}/start")
    public PlayerPathCultivation startCultivation(
            @PathVariable Long playerId,
            @PathVariable Byte pathId) {
        return playerPathCultivationService.startCultivation(playerId, pathId);
    }

    @PostMapping("/{pathId}/collect")
    public PlayerPathCultivation collectTuVi(
            @PathVariable Long playerId,
            @PathVariable Byte pathId) {
        return playerPathCultivationService.collectTuVi(playerId, pathId);
    }
}