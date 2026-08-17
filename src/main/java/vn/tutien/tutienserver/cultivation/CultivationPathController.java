package vn.tutien.tutienserver.cultivation;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/cultivation-paths")
@RequiredArgsConstructor
public class CultivationPathController {

    private final CultivationPathService cultivationPathService;

    @GetMapping
    public List<CultivationPath> getAllPaths() {
        return cultivationPathService.getAllPaths();
    }
}