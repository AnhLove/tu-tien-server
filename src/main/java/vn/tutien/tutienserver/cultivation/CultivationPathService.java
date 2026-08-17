package vn.tutien.tutienserver.cultivation;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CultivationPathService {

    private final CultivationPathRepository cultivationPathRepository;

    public List<CultivationPath> getAllPaths() {
        return cultivationPathRepository.findAll();
    }
}