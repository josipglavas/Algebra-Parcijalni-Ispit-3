package hr.algebra.service.impl;

import hr.algebra.model.Upis;
import hr.algebra.model.Polaznik;
import hr.algebra.model.ProgramObrazovanja;
import hr.algebra.dto.UpisDTO;
import hr.algebra.repository.UpisRepository;
import hr.algebra.repository.PolaznikRepository;
import hr.algebra.repository.ProgramObrazovanjaRepository;
import hr.algebra.service.UpisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UpisServiceImpl implements UpisService {
    private final UpisRepository repository;
    private final PolaznikRepository polaznikRepository;
    private final ProgramObrazovanjaRepository programObrazovanjaRepository;

    @Autowired
    public UpisServiceImpl(UpisRepository repository, PolaznikRepository polaznikRepository, ProgramObrazovanjaRepository programObrazovanjaRepository) {
        this.repository = repository;
        this.polaznikRepository = polaznikRepository;
        this.programObrazovanjaRepository = programObrazovanjaRepository;
    }

    @Override
    public List<UpisDTO> getAll() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public Optional<UpisDTO> getById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    public UpisDTO create(UpisDTO dto) {
        Upis upis = new Upis();
        Polaznik polaznik = polaznikRepository.findById(dto.getIdPolaznik()).orElseThrow();
        ProgramObrazovanja program = programObrazovanjaRepository.findById(dto.getIdProgramObrazovanja()).orElseThrow();
        upis.setPolaznik(polaznik);
        upis.setProgramObrazovanja(program);
        return toDTO(repository.save(upis));
    }

    public UpisDTO update(Long id, UpisDTO dto) {
        Upis upis = repository.findById(id).orElseThrow();
        Polaznik polaznik = polaznikRepository.findById(dto.getIdPolaznik()).orElseThrow();
        ProgramObrazovanja program = programObrazovanjaRepository.findById(dto.getIdProgramObrazovanja()).orElseThrow();
        upis.setPolaznik(polaznik);
        upis.setProgramObrazovanja(program);
        return toDTO(repository.save(upis));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    private UpisDTO toDTO(Upis upis) {
        UpisDTO dto = new UpisDTO();
        dto.setUpisID(upis.getUpisID());
        dto.setIdPolaznik(upis.getPolaznik().getPolaznikID());
        dto.setIdProgramObrazovanja(upis.getProgramObrazovanja().getProgramObrazovanjaID());
        return dto;
    }
}
