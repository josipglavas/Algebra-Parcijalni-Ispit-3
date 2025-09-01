package hr.algebra.model;

import jakarta.persistence.*;
import java.util.Set;

@Entity
public class Polaznik {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long polaznikID;
    private String ime;
    private String prezime;

    @OneToMany(mappedBy = "polaznik")
    private Set<Upis> upisi;

    // Getteri i setteri
    public Long getPolaznikID() { return polaznikID; }
    public void setPolaznikID(Long polaznikID) { this.polaznikID = polaznikID; }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public Set<Upis> getUpisi() { return upisi; }
    public void setUpisi(Set<Upis> upisi) { this.upisi = upisi; }
}
