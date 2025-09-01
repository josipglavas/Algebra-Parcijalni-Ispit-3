package hr.algebra.service;

import hr.algebra.dto.PolaznikDTO;
import java.util.List;
import java.util.Optional;

public interface PolaznikService {
    List<PolaznikDTO> getAll();
    Optional<PolaznikDTO> getById(Long id);
    PolaznikDTO create(PolaznikDTO dto);
    PolaznikDTO update(Long id, PolaznikDTO dto);
    void delete(Long id);
}
