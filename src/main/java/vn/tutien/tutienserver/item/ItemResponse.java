package vn.tutien.tutienserver.item;

public record ItemResponse(
        Long id,
        String name,
        String type,
        String typeLabel,
        String rarity,
        String rarityLabel,
        Byte pathId,
        Byte realmLevel,
        String description
) {
    public static ItemResponse fromEntity(Item item) {
        return new ItemResponse(
                item.getId(),
                item.getName(),
                item.getType().name(),
                toTypeLabel(item.getType()),
                item.getRarity().name(),
                toRarityLabel(item.getRarity()),
                item.getPathId(),
                item.getRealmLevel(),
                item.getDescription()
        );
    }

    private static String toTypeLabel(Item.Type type) {
        return switch (type) {
            case pill -> "Đan dược";
            case equipment -> "Trang bị";
            case herb -> "Dược liệu";
            case enhance_material -> "Vật liệu cường hóa";
            case refine_material -> "Vật liệu tinh luyện";
            case talisman -> "Phù lục";
            case gem -> "Ngọc khảm";
            case misc -> "Vật phẩm khác";
        };
    }

    private static String toRarityLabel(Item.Rarity rarity) {
        return switch (rarity) {
            case pho_thong -> "Phổ thông";
            case hiem -> "Hiếm";
            case su_thi -> "Sử thi";
        };
    }
}