package vn.tutien.tutienserver.player;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService playerService;

    @GetMapping
    public List<PlayerResponse> getAllPlayers() {
        return playerService.getAllPlayers().stream()
                .map(PlayerResponse::fromEntity)
                .toList();
    }

    @GetMapping("/{id}")
    public PlayerResponse getById(@PathVariable Long id) {
        return PlayerResponse.fromEntity(playerService.findById(id));
    }

    @PostMapping
    public ResponseEntity<PlayerResponse> createPlayer(@Valid @RequestBody CreatePlayerRequest request) {
        Player created = playerService.createPlayer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(PlayerResponse.fromEntity(created));
    }
}