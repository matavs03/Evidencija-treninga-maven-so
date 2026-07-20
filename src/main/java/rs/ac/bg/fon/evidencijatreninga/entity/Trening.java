package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "trening")
public class Trening {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrening;

    private String naziv;

    private String opis;

    public Trening() {
    }

    public Trening(String naziv, String opis) {
        setNaziv(naziv);
        setOpis(opis);
    }

    public Long getIdTrening() {
        return idTrening;
    }

    public void setIdTrening(Long idTrening) {
        this.idTrening = idTrening;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv == null) {
            throw new NullPointerException("Naziv ne sme biti null");
        }
        if (naziv.isBlank()) {
            throw new IllegalArgumentException("Naziv ne sme biti prazan");
        }
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        if (opis == null) {
            throw new NullPointerException("Opis ne sme biti null");
        }
        if (opis.isBlank()) {
            throw new IllegalArgumentException("Opis ne sme biti prazan");
        }
        this.opis = opis;
    }

    @Override
    public String toString() {
        return "Trening{" +
                "idTrening=" + idTrening +
                ", naziv='" + naziv + '\'' +
                ", opis='" + opis + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Trening that = (Trening) o;
        return Objects.equals(idTrening, that.idTrening)
                && Objects.equals(naziv, that.naziv)
                && Objects.equals(opis, that.opis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTrening, naziv, opis);
    }
}
