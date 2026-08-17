package vn.tutien.tutienserver.item;

public class ItemNotFoundException extends RuntimeException {
    public ItemNotFoundException(Long id) {
        super("Không tìm thấy item với id: " + id);
    }
}