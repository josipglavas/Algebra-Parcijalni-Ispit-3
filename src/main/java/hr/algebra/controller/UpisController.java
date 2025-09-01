package hr.algebra.controller;

import hr.algebra.dto.UpisDTO;
import hr.algebra.service.UpisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/upisi")
public class UpisController {
    @Autowired
    private UpisService upisService;

    @GetMapping
    public List<UpisDTO> getAll() {
        return upisService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<UpisDTO> getById(@PathVariable Long id) {
        return upisService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UpisDTO> create(@Valid @RequestBody UpisDTO dto) {
        return ResponseEntity.ok(upisService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpisDTO> update(@PathVariable Long id, @Valid @RequestBody UpisDTO dto) {
        return ResponseEntity.ok(upisService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        upisService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
