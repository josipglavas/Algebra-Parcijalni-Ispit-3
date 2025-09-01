package hr.algebra.service;

import hr.algebra.dto.UpisDTO;
import java.util.List;
import java.util.Optional;

public interface UpisService {
    List<UpisDTO> getAll();
    Optional<UpisDTO> getById(Long id);
    UpisDTO create(UpisDTO dto);
    UpisDTO update(Long id, UpisDTO dto);
    void delete(Long id);
}
