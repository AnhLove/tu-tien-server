package vn.tutien.tutienserver.player;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.tutien.tutienserver.cultivation.CultivationPath;
import vn.tutien.tutienserver.cultivation.CultivationPathRepository;
import vn.tutien.tutienserver.cultivation.PlayerLinhCan;
import vn.tutien.tutienserver.cultivation.PlayerLinhCanRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository playerRepository;
    private final CultivationPathRepository cultivationPathRepository;
    private final PlayerLinhCanRepository playerLinhCanRepository;

    public List<Player> getAllPlayers() {
        return playerRepository.findAll();
    }

    public Player findById(Long id) {
        return playerRepository.findById(id)
                .orElseThrow(() -> new PlayerNotFoundException(id));
    }

    @Transactional
    public Player createPlayer(CreatePlayerRequest request) {
        Player player = new Player();
        player.setUsername(request.username());
        player.setCharacterName(request.characterName());
        player.setReputation(0);
        player.setCurrencyLow(0L);
        player.setCurrencyMid(0L);
        player.setCurrencyHigh(0L);
        player.setCreatedAt(LocalDateTime.now());
        Player savedPlayer = playerRepository.save(player);

        CultivationPath phapPath = cultivationPathRepository.findByCode("PHAP")
                .orElseThrow(() -> new IllegalStateException("Chưa seed cultivation_path PHAP trong DB"));

        PlayerLinhCan linhCan = new PlayerLinhCan();
        linhCan.setPlayerId(savedPlayer.getId());
        linhCan.setPathId(phapPath.getId());
        linhCan.setQuality(PlayerLinhCan.Quality.thuong);
        linhCan.setAcquiredAt(LocalDateTime.now());
        playerLinhCanRepository.save(linhCan);

        return savedPlayer;
    }
}