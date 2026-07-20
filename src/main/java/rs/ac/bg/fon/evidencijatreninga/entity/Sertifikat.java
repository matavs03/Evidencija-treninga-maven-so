package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "sertifikat")
public class Sertifikat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idSertifikat;

    private String naziv;

    private String institucija;

    public Sertifikat() {
    }

    public Sertifikat(String naziv, String institucija) {
        setNaziv(naziv);
        setInstitucija(institucija);
    }

    public Long getIdSertifikat() {
        return idSertifikat;
    }

    public void setIdSertifikat(Long idSertifikat) {
        this.idSertifikat = idSertifikat;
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

    public String getInstitucija() {
        return institucija;
    }

    public void setInstitucija(String institucija) {
        if (institucija == null) {
            throw new NullPointerException("Institucija ne sme biti null");
        }
        if (institucija.isBlank()) {
            throw new IllegalArgumentException("Institucija ne sme biti prazna");
        }
        this.institucija = institucija;
    }

    @Override
    public String toString() {
        return "Sertifikat{" +
                "idSertifikat=" + idSertifikat +
                ", naziv='" + naziv + '\'' +
                ", institucija='" + institucija + '\'' +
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
        Sertifikat that = (Sertifikat) o;
        return Objects.equals(idSertifikat, that.idSertifikat)
                && Objects.equals(naziv, that.naziv)
                && Objects.equals(institucija, that.institucija);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idSertifikat, naziv, institucija);
    }
}
