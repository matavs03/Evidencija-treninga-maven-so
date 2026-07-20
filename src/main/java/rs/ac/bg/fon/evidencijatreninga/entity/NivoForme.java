package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.Objects;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "nivo_forme")
public class NivoForme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idNivoForme;

    private String opis;

    public NivoForme() {
    }

    public NivoForme(String opis) {
        setOpis(opis);
    }

    public Long getIdNivoForme() {
        return idNivoForme;
    }

    public void setIdNivoForme(Long idNivoForme) {
        this.idNivoForme = idNivoForme;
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
        return "NivoForme{" +
                "idNivoForme=" + idNivoForme +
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
        NivoForme that = (NivoForme) o;
        return Objects.equals(idNivoForme, that.idNivoForme) && Objects.equals(opis, that.opis);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idNivoForme, opis);
    }
}
