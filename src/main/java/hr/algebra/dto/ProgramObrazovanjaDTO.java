package hr.algebra.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProgramObrazovanjaDTO {
    private Long programObrazovanjaID;

    @NotBlank
    @Size(min = 2, max = 100)
    private String naziv;

    @NotBlank
    @Size(min = 1, max = 10)
    private String csvet;

    // getteri i setteri
    public Long getProgramObrazovanjaID() { return programObrazovanjaID; }
    public void setProgramObrazovanjaID(Long programObrazovanjaID) { this.programObrazovanjaID = programObrazovanjaID; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getCsvet() { return csvet; }
    public void setCsvet(String csvet) { this.csvet = csvet; }
}
