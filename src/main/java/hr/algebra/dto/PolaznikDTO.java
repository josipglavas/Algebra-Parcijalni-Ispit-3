package hr.algebra.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PolaznikDTO {
    private Long polaznikID;

    @NotBlank
    @Size(min = 2, max = 50)
    private String ime;

    @NotBlank
    @Size(min = 2, max = 50)
    private String prezime;

    // getteri i setteri
    public Long getPolaznikID() { return polaznikID; }
    public void setPolaznikID(Long polaznikID) { this.polaznikID = polaznikID; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
}
