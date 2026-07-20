package rs.ac.bg.fon.evidencijatreninga.entity;

import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "evaluacija_trkaca")
public class EvaluacijaTrkaca {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvaluacija;

    private LocalDate datumEvaluacije;

    private int ocena;

    private String komentar;

    @ManyToOne
    @JoinColumn(name = "id_trkac")
    @JsonBackReference
    private Trkac trkac;

    public EvaluacijaTrkaca() {
    }

    public EvaluacijaTrkaca(LocalDate datumEvaluacije, int ocena, String komentar) {
        setDatumEvaluacije(datumEvaluacije);
        setOcena(ocena);
        setKomentar(komentar);
    }

    public Long getIdEvaluacija() {
        return idEvaluacija;
    }

    public void setIdEvaluacija(Long idEvaluacija) {
        this.idEvaluacija = idEvaluacija;
    }

    public LocalDate getDatumEvaluacije() {
        return datumEvaluacije;
    }

    public void setDatumEvaluacije(LocalDate datumEvaluacije) {
        if (datumEvaluacije == null) {
            throw new NullPointerException("Datum evaluacije ne sme biti null");
        }
        if (datumEvaluacije.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum evaluacije ne sme biti u budućnosti");
        }
        this.datumEvaluacije = datumEvaluacije;
    }

    public int getOcena() {
        return ocena;
    }

    public void setOcena(int ocena) {
        if (ocena < 1 || ocena > 5) {
            throw new IllegalArgumentException("Ocena mora biti u opsegu od 1 do 5");
        }
        this.ocena = ocena;
    }

    public String getKomentar() {
        return komentar;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }

    public Trkac getTrkac() {
        return trkac;
    }

    public void setTrkac(Trkac trkac) {
        if (trkac == null) {
            throw new NullPointerException("Trkač ne sme biti null");
        }
        this.trkac = trkac;
    }

    @Override
    public String toString() {
        return "EvaluacijaTrkaca{" +
                "idEvaluacija=" + idEvaluacija +
                ", datumEvaluacije=" + datumEvaluacije +
                ", ocena=" + ocena +
                ", komentar='" + komentar + '\'' +
                ", trkac=" + (trkac != null ? trkac.getIdTrkac() : null) +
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
        EvaluacijaTrkaca that = (EvaluacijaTrkaca) o;
        return ocena == that.ocena
                && Objects.equals(idEvaluacija, that.idEvaluacija)
                && Objects.equals(datumEvaluacije, that.datumEvaluacije)
                && Objects.equals(komentar, that.komentar)
                && Objects.equals(trkac, that.trkac);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEvaluacija, datumEvaluacije, ocena, komentar, trkac);
    }
}
