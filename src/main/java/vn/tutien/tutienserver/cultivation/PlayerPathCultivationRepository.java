package vn.tutien.tutienserver.cultivation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayerPathCultivationRepository
        extends JpaRepository<PlayerPathCultivation, PlayerPathCultivationId> {

    List<PlayerPathCultivation> findById_PlayerId(Long playerId);
    long countById_PlayerIdAndIsActiveTrue(Long playerId);
}