package vn.tutien.tutienserver.cultivation;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RealmConfigRepository extends JpaRepository<RealmConfig, Byte> {
}