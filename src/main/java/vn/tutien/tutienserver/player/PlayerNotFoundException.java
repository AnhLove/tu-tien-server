package vn.tutien.tutienserver.player;

public class PlayerNotFoundException extends RuntimeException {
    public PlayerNotFoundException(Long id) {
        super("Không tìm thấy player với id: " + id);
    }
}