package hr.algebra.service.impl;

import hr.algebra.model.ProgramObrazovanja;
import hr.algebra.dto.ProgramObrazovanjaDTO;
import hr.algebra.repository.ProgramObrazovanjaRepository;
import hr.algebra.service.ProgramObrazovanjaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProgramObrazovanjaServiceImpl implements ProgramObrazovanjaService {
    private final ProgramObrazovanjaRepository repository;

    @Autowired
    public ProgramObrazovanjaServiceImpl(ProgramObrazovanjaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ProgramObrazovanjaDTO> getAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<ProgramObrazovanjaDTO> getById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    public ProgramObrazovanjaDTO create(ProgramObrazovanjaDTO dto) {
        ProgramObrazovanja po = new ProgramObrazovanja();
        po.setNaziv(dto.getNaziv());
        po.setCsvet(dto.getCsvet());
        return toDTO(repository.save(po));
    }

    public ProgramObrazovanjaDTO update(Long id, ProgramObrazovanjaDTO dto) {
        ProgramObrazovanja po = repository.findById(id).orElseThrow();
        po.setNaziv(dto.getNaziv());
        po.setCsvet(dto.getCsvet());
        return toDTO(repository.save(po));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private ProgramObrazovanjaDTO toDTO(ProgramObrazovanja po) {
        ProgramObrazovanjaDTO dto = new ProgramObrazovanjaDTO();
        dto.setProgramObrazovanjaID(po.getProgramObrazovanjaID());
        dto.setNaziv(po.getNaziv());
        dto.setCsvet(po.getCsvet());
        return dto;
    }
}
