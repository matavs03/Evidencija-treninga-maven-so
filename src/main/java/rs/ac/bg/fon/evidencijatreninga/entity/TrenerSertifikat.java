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
@Table(name = "trener_sertifikat")
public class TrenerSertifikat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrenerSertifikat;

    private LocalDate datumIzdavanja;

    @ManyToOne
    @JoinColumn(name = "id_trener")
    @JsonBackReference
    private Trener trener;

    @ManyToOne
    @JoinColumn(name = "id_sertifikat")
    private Sertifikat sertifikat;

    public TrenerSertifikat() {
    }

    public TrenerSertifikat(LocalDate datumIzdavanja, Trener trener, Sertifikat sertifikat) {
        setDatumIzdavanja(datumIzdavanja);
        setTrener(trener);
        setSertifikat(sertifikat);
    }

    public Long getIdTrenerSertifikat() {
        return idTrenerSertifikat;
    }

    public void setIdTrenerSertifikat(Long idTrenerSertifikat) {
        this.idTrenerSertifikat = idTrenerSertifikat;
    }

    public LocalDate getDatumIzdavanja() {
        return datumIzdavanja;
    }

    public void setDatumIzdavanja(LocalDate datumIzdavanja) {
        if (datumIzdavanja == null) {
            throw new NullPointerException("Datum izdavanja ne sme biti null");
        }
        if (datumIzdavanja.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Datum izdavanja ne sme biti u budućnosti");
        }
        this.datumIzdavanja = datumIzdavanja;
    }

    public Trener getTrener() {
        return trener;
    }

    public void setTrener(Trener trener) {
        if (trener == null) {
            throw new NullPointerException("Trener ne sme biti null");
        }
        this.trener = trener;
    }

    public Sertifikat getSertifikat() {
        return sertifikat;
    }

    public void setSertifikat(Sertifikat sertifikat) {
        if (sertifikat == null) {
            throw new NullPointerException("Sertifikat ne sme biti null");
        }
        this.sertifikat = sertifikat;
    }

    @Override
    public String toString() {
        return "TrenerSertifikat{" +
                "idTrenerSertifikat=" + idTrenerSertifikat +
                ", datumIzdavanja=" + datumIzdavanja +
                ", trener=" + (trener != null ? trener.getUsername() : null) +
                ", sertifikat=" + (sertifikat != null ? sertifikat.getNaziv() : null) +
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
        TrenerSertifikat that = (TrenerSertifikat) o;
        return Objects.equals(idTrenerSertifikat, that.idTrenerSertifikat)
                && Objects.equals(datumIzdavanja, that.datumIzdavanja)
                && Objects.equals(trener, that.trener)
                && Objects.equals(sertifikat, that.sertifikat);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTrenerSertifikat, datumIzdavanja, trener, sertifikat);
    }
}
