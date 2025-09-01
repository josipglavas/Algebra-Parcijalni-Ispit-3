package hr.algebra.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class ProgramObrazovanja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long programObrazovanjaID;
    private String naziv;
    private String csvet;

    @OneToMany(mappedBy = "programObrazovanja")
    private Set<Upis> upisi;

    // Getteri i setteri
    public Long getProgramObrazovanjaID() { return programObrazovanjaID; }
    public void setProgramObrazovanjaID(Long programObrazovanjaID) { this.programObrazovanjaID = programObrazovanjaID; }
    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }
    public String getCsvet() { return csvet; }
    public void setCsvet(String csvet) { this.csvet = csvet; }
    public Set<Upis> getUpisi() { return upisi; }
    public void setUpisi(Set<Upis> upisi) { this.upisi = upisi; }
}
