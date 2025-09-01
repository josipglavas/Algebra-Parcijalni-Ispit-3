package hr.algebra.controller;

import hr.algebra.dto.ProgramObrazovanjaDTO;
import hr.algebra.service.ProgramObrazovanjaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/programi")
public class ProgramObrazovanjaController {
    @Autowired
    private ProgramObrazovanjaService programObrazovanjaService;

    @GetMapping
    public List<ProgramObrazovanjaDTO> getAll() {
        return programObrazovanjaService.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProgramObrazovanjaDTO> getById(@PathVariable Long id) {
        return programObrazovanjaService.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ProgramObrazovanjaDTO> create(@Valid @RequestBody ProgramObrazovanjaDTO dto) {
        return ResponseEntity.ok(programObrazovanjaService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgramObrazovanjaDTO> update(@PathVariable Long id, @Valid @RequestBody ProgramObrazovanjaDTO dto) {
        return ResponseEntity.ok(programObrazovanjaService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        programObrazovanjaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
