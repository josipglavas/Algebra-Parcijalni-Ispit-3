package hr.algebra.service.impl;

import hr.algebra.model.Polaznik;
import hr.algebra.dto.PolaznikDTO;
import hr.algebra.repository.PolaznikRepository;
import hr.algebra.service.PolaznikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PolaznikServiceImpl implements PolaznikService {
    private final PolaznikRepository polaznikRepository;

    @Autowired
    public PolaznikServiceImpl(PolaznikRepository polaznikRepository) {
        this.polaznikRepository = polaznikRepository;
    }

    @Override
    public List<PolaznikDTO> getAll() {
        return polaznikRepository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<PolaznikDTO> getById(Long id) {
        return polaznikRepository.findById(id).map(this::toDTO);
    }

    public PolaznikDTO create(PolaznikDTO dto) {
        Polaznik polaznik = new Polaznik();
        polaznik.setIme(dto.getIme());
        polaznik.setPrezime(dto.getPrezime());
        return toDTO(polaznikRepository.save(polaznik));
    }

    public PolaznikDTO update(Long id, PolaznikDTO dto) {
        Polaznik polaznik = polaznikRepository.findById(id).orElseThrow();
        polaznik.setIme(dto.getIme());
        polaznik.setPrezime(dto.getPrezime());
        return toDTO(polaznikRepository.save(polaznik));
    }

    public void delete(Long id) {
        polaznikRepository.deleteById(id);
    }

    private PolaznikDTO toDTO(Polaznik p) {
        PolaznikDTO dto = new PolaznikDTO();
        dto.setPolaznikID(p.getPolaznikID());
        dto.setIme(p.getIme());
        dto.setPrezime(p.getPrezime());
        return dto;
    }
}
