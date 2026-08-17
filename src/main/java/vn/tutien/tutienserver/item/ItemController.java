package vn.tutien.tutienserver.item;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {
    private final ItemService itemService;

    @GetMapping
    public List<ItemResponse> getAllItems() {
        return itemService.getAllItems().stream().map(ItemResponse::fromEntity).toList();
    }

    @GetMapping("/{id}")
    public ItemResponse getById(@PathVariable Long id){
        return ItemResponse.fromEntity(itemService.findById(id));
    }
}
