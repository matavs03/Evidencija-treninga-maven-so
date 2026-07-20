package rs.ac.bg.fon.evidencijatreninga.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "evidencija_treninga")
public class EvidencijaTreninga {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvidencijaTreninga;

    private LocalDate datumPocetka;

    private LocalDate datumKraja;

    private int brojTreninga;

    private double prosecnaOcena;

    @ManyToOne
    @JoinColumn(name = "id_trener")
    private Trener trener;

    @ManyToOne
    @JoinColumn(name = "id_trkac")
    private Trkac trkac;

    @OneToMany(mappedBy = "evidencijaTreninga", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<StavkaEvidencijeTreninga> stavke = new ArrayList<>();

    public EvidencijaTreninga() {
    }

    public EvidencijaTreninga(LocalDate datumPocetka, LocalDate datumKraja, Trener trener, Trkac trkac) {
        setDatumPocetka(datumPocetka);
        setDatumKraja(datumKraja);
        setTrener(trener);
        setTrkac(trkac);
        this.brojTreninga = 0;
        this.prosecnaOcena = 0;
    }

    public void dodajStavku(StavkaEvidencijeTreninga stavka) {
        if (stavka == null) {
            throw new NullPointerException("Stavka ne sme biti null");
        }
        stavka.setEvidencijaTreninga(this);
        stavke.add(stavka);
    }

    public void preracunajProsecnuOcenu() {
        if (stavke.isEmpty()) {
            prosecnaOcena = 0;
            brojTreninga = 0;
            return;
        }
        prosecnaOcena = stavke.stream().mapToInt(StavkaEvidencijeTreninga::getOcena).average().orElse(0);
        brojTreninga = stavke.size();
    }

    public Long getIdEvidencijaTreninga() {
        return idEvidencijaTreninga;
    }

    public void setIdEvidencijaTreninga(Long idEvidencijaTreninga) {
        this.idEvidencijaTreninga = idEvidencijaTreninga;
    }

    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    public void setDatumPocetka(LocalDate datumPocetka) {
        if (datumPocetka == null) {
            throw new NullPointerException("Datum početka ne sme biti null");
        }
        if (datumKraja != null && datumKraja.isBefore(datumPocetka)) {
            throw new IllegalArgumentException("Datum kraja ne sme biti pre datuma početka");
        }
        this.datumPocetka = datumPocetka;
    }

    public LocalDate getDatumKraja() {
        return datumKraja;
    }

    public void setDatumKraja(LocalDate datumKraja) {
        if (datumKraja == null) {
            throw new NullPointerException("Datum kraja ne sme biti null");
        }
        if (datumPocetka != null && datumKraja.isBefore(datumPocetka)) {
            throw new IllegalArgumentException("Datum kraja ne sme biti pre datuma početka");
        }
        this.datumKraja = datumKraja;
    }

    public int getBrojTreninga() {
        return brojTreninga;
    }

    public void setBrojTreninga(int brojTreninga) {
        if (brojTreninga < 0) {
            throw new IllegalArgumentException("Broj treninga ne sme biti negativan");
        }
        this.brojTreninga = brojTreninga;
    }

    public double getProsecnaOcena() {
        return prosecnaOcena;
    }

    public void setProsecnaOcena(double prosecnaOcena) {
        this.prosecnaOcena = prosecnaOcena;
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

    public Trkac getTrkac() {
        return trkac;
    }

    public void setTrkac(Trkac trkac) {
        if (trkac == null) {
            throw new NullPointerException("Trkač ne sme biti null");
        }
        this.trkac = trkac;
    }

    public List<StavkaEvidencijeTreninga> getStavke() {
        return stavke;
    }

    public void setStavke(List<StavkaEvidencijeTreninga> stavke) {
        if (stavke == null) {
            throw new NullPointerException("Lista stavki ne sme biti null");
        }
        this.stavke = stavke;
    }

    @Override
    public String toString() {
        return "EvidencijaTreninga{" +
                "idEvidencijaTreninga=" + idEvidencijaTreninga +
                ", datumPocetka=" + datumPocetka +
                ", datumKraja=" + datumKraja +
                ", brojTreninga=" + brojTreninga +
                ", prosecnaOcena=" + prosecnaOcena +
                ", trener=" + (trener != null ? trener.getUsername() : null) +
                ", trkac=" + (trkac != null ? trkac.getIme() + " " + trkac.getPrezime() : null) +
                ", brojStavki=" + stavke.size() +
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
        EvidencijaTreninga that = (EvidencijaTreninga) o;
        return brojTreninga == that.brojTreninga
                && Double.compare(prosecnaOcena, that.prosecnaOcena) == 0
                && Objects.equals(idEvidencijaTreninga, that.idEvidencijaTreninga)
                && Objects.equals(datumPocetka, that.datumPocetka)
                && Objects.equals(datumKraja, that.datumKraja)
                && Objects.equals(trener, that.trener)
                && Objects.equals(trkac, that.trkac);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idEvidencijaTreninga, datumPocetka, datumKraja, brojTreninga, prosecnaOcena, trener, trkac);
    }
}
