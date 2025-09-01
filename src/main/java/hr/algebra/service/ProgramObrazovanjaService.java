package hr.algebra.service;

import hr.algebra.dto.ProgramObrazovanjaDTO;
import java.util.List;
import java.util.Optional;

public interface ProgramObrazovanjaService {
    List<ProgramObrazovanjaDTO> getAll();
    Optional<ProgramObrazovanjaDTO> getById(Long id);
    ProgramObrazovanjaDTO create(ProgramObrazovanjaDTO dto);
    ProgramObrazovanjaDTO update(Long id, ProgramObrazovanjaDTO dto);
    void delete(Long id);
}
