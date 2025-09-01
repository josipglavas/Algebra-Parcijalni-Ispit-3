package hr.algebra.dto;

import jakarta.validation.constraints.NotNull;

public class UpisDTO {
    private Long upisID;

    @NotNull
    private Long idPolaznik;

    @NotNull
    private Long idProgramObrazovanja;

    // getteri i setteri
    public Long getUpisID() { return upisID; }
    public void setUpisID(Long upisID) { this.upisID = upisID; }
    public Long getIdPolaznik() { return idPolaznik; }
    public void setIdPolaznik(Long idPolaznik) { this.idPolaznik = idPolaznik; }
    public Long getIdProgramObrazovanja() { return idProgramObrazovanja; }
    public void setIdProgramObrazovanja(Long idProgramObrazovanja) { this.idProgramObrazovanja = idProgramObrazovanja; }
}
