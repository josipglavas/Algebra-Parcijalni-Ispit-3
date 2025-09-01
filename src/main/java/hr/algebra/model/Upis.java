package hr.algebra.model;

import jakarta.persistence.*;

@Entity
public class Upis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long upisID;

    @ManyToOne
    @JoinColumn(name = "idPolaznik")
    private Polaznik polaznik;

    @ManyToOne
    @JoinColumn(name = "idProgramObrazovanja")
    private ProgramObrazovanja programObrazovanja;

    // Getteri i setteri
    public Long getUpisID() { return upisID; }
    public void setUpisID(Long upisID) { this.upisID = upisID; }
    public Polaznik getPolaznik() { return polaznik; }
    public void setPolaznik(Polaznik polaznik) { this.polaznik = polaznik; }
    public ProgramObrazovanja getProgramObrazovanja() { return programObrazovanja; }
    public void setProgramObrazovanja(ProgramObrazovanja programObrazovanja) { this.programObrazovanja = programObrazovanja; }
}
