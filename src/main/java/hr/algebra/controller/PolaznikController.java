package hr.algebra.controller;

import hr.algebra.dto.PolaznikDTO;
import hr.algebra.model.Polaznik;
import hr.algebra.service.PolaznikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/polaznici")
public class PolaznikController {
    @Autowired
    private PolaznikService polaznikService;

    @GetMapping
    public List<PolaznikDTO> getAll() {
        return polaznikService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PolaznikDTO> getById(@PathVariable Long id) {
        return polaznikService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<PolaznikDTO> create(@Valid @RequestBody PolaznikDTO dto) {
        return ResponseEntity.ok(polaznikService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PolaznikDTO> update(@PathVariable Long id, @Valid @RequestBody PolaznikDTO dto) {
        return ResponseEntity.ok(polaznikService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        polaznikService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
