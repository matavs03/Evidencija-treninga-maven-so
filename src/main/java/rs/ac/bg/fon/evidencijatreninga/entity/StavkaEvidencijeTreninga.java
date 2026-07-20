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
@Table(name = "stavka_evidencije_treninga")
public class StavkaEvidencijeTreninga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idStavka;

    private int rb;

    private LocalDate datumPrisustva;

    private int ocena;

    @ManyToOne
    @JoinColumn(name = "id_evidencija")
    @JsonBackReference
    private EvidencijaTreninga evidencijaTreninga;

    @ManyToOne
    @JoinColumn(name = "id_trening")
    private Trening trening;

    public StavkaEvidencijeTreninga() {
    }

    public StavkaEvidencijeTreninga(int rb, LocalDate datumPrisustva, int ocena, Trening trening) {
        setRb(rb);
        setDatumPrisustva(datumPrisustva);
        setOcena(ocena);
        setTrening(trening);
    }

    public Long getIdStavka() {
        return idStavka;
    }

    public void setIdStavka(Long idStavka) {
        this.idStavka = idStavka;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        if (rb <= 0) {
            throw new IllegalArgumentException("Redni broj mora biti pozitivan");
        }
        this.rb = rb;
    }

    public LocalDate getDatumPrisustva() {
        return datumPrisustva;
    }

    public void setDatumPrisustva(LocalDate datumPrisustva) {
        if (datumPrisustva == null) {
            throw new NullPointerException("Datum prisustva ne sme biti null");
        }
        this.datumPrisustva = datumPrisustva;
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

    public EvidencijaTreninga getEvidencijaTreninga() {
        return evidencijaTreninga;
    }

    public void setEvidencijaTreninga(EvidencijaTreninga evidencijaTreninga) {
        if (evidencijaTreninga == null) {
            throw new NullPointerException("Evidencija treninga ne sme biti null");
        }
        this.evidencijaTreninga = evidencijaTreninga;
    }

    public Trening getTrening() {
        return trening;
    }

    public void setTrening(Trening trening) {
        if (trening == null) {
            throw new NullPointerException("Trening ne sme biti null");
        }
        this.trening = trening;
    }

    @Override
    public String toString() {
        return "StavkaEvidencijeTreninga{" +
                "idStavka=" + idStavka +
                ", rb=" + rb +
                ", datumPrisustva=" + datumPrisustva +
                ", ocena=" + ocena +
                ", trening=" + trening +
                ", evidencijaTreninga=" + (evidencijaTreninga != null ? evidencijaTreninga.getIdEvidencijaTreninga() : null) +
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
        StavkaEvidencijeTreninga that = (StavkaEvidencijeTreninga) o;
        return rb == that.rb
                && ocena == that.ocena
                && Objects.equals(idStavka, that.idStavka)
                && Objects.equals(datumPrisustva, that.datumPrisustva)
                && Objects.equals(trening, that.trening)
                && Objects.equals(evidencijaTreninga, that.evidencijaTreninga);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idStavka, rb, datumPrisustva, ocena, trening, evidencijaTreninga);
    }
}
