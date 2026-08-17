package vn.tutien.tutienserver.cultivation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CultivationPathRepository extends JpaRepository<CultivationPath, Byte> {
    Optional<CultivationPath> findByCode(String code);
}