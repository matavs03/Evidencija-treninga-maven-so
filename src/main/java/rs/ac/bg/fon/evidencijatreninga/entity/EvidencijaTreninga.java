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

/**
 * Evidencija treninga koju trener vodi za jednog trkaca, u periodu od
 * datumPocetka do datumKraja. Sastoji se od stavki (pojedinacnih odrzanih
 * treninga), a brojTreninga i prosecnaOcena se racunaju na osnovu tih stavki
 * preko metode preracunajProsecnuOcenu.
 *
 * @author matavs03
 */
@Entity
@Table(name = "evidencija_treninga")
public class EvidencijaTreninga {

    /** Identifikator evidencije u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEvidencijaTreninga;

    /** Datum od kog vazi evidencija. */
    private LocalDate datumPocetka;

    /** Datum do kog vazi evidencija, ne sme biti pre datumPocetka. */
    private LocalDate datumKraja;

    /** Broj odrzanih treninga, racuna se preko preracunajProsecnuOcenu. */
    private int brojTreninga;

    /** Prosecna ocena svih stavki, racuna se preko preracunajProsecnuOcenu. */
    private double prosecnaOcena;

    /** Trener koji vodi evidenciju. */
    @ManyToOne
    @JoinColumn(name = "id_trener")
    private Trener trener;

    /** Trkac za kog se vodi evidencija. */
    @ManyToOne
    @JoinColumn(name = "id_trkac")
    private Trkac trkac;

    /** Stavke evidencije, po jedna za svaki odrzan trening. */
    @OneToMany(mappedBy = "evidencijaTreninga", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<StavkaEvidencijeTreninga> stavke = new ArrayList<>();

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public EvidencijaTreninga() {
    }

    /**
     * Pravi novu evidenciju treninga. brojTreninga i prosecnaOcena pocinju od 0,
     * jer evidencija na pocetku nema nijednu stavku.
     *
     * @param datumPocetka datum od kog vazi evidencija, ne sme biti null
     * @param datumKraja   datum do kog vazi evidencija, ne sme biti null ni pre datumPocetka
     * @param trener       trener koji vodi evidenciju, ne sme biti null
     * @param trkac        trkac za kog se vodi evidencija, ne sme biti null
     * @throws java.lang.NullPointerException     ako je neki od parametara null
     * @throws java.lang.IllegalArgumentException ako je datumKraja pre datumPocetka
     */
    public EvidencijaTreninga(LocalDate datumPocetka, LocalDate datumKraja, Trener trener, Trkac trkac) {
        setDatumPocetka(datumPocetka);
        setDatumKraja(datumKraja);
        setTrener(trener);
        setTrkac(trkac);
        this.brojTreninga = 0;
        this.prosecnaOcena = 0;
    }

    /**
     * Dodaje stavku u evidenciju i postavlja povratnu vezu stavke ka ovoj
     * evidenciji. Ne racuna prosecnu ocenu automatski, za to treba pozvati
     * preracunajProsecnuOcenu.
     *
     * @param stavka stavka koja se dodaje, ne sme biti null
     * @throws java.lang.NullPointerException ako je stavka null
     */
    public void dodajStavku(StavkaEvidencijeTreninga stavka) {
        if (stavka == null) {
            throw new NullPointerException("Stavka ne sme biti null");
        }
        stavka.setEvidencijaTreninga(this);
        stavke.add(stavka);
    }

    /**
     * Ponovo racuna prosecnaOcena i brojTreninga na osnovu trenutnih stavki. Ako
     * evidencija nema nijednu stavku, oba polja se postavljaju na 0.
     */
    public void preracunajProsecnuOcenu() {
        if (stavke.isEmpty()) {
            prosecnaOcena = 0;
            brojTreninga = 0;
            return;
        }
        prosecnaOcena = stavke.stream().mapToInt(StavkaEvidencijeTreninga::getOcena).average().orElse(0);
        brojTreninga = stavke.size();
    }

    /**
     * @return id evidencije, ili null ako jos nije sacuvana u bazi
     */
    public Long getIdEvidencijaTreninga() {
        return idEvidencijaTreninga;
    }

    /**
     * @param idEvidencijaTreninga novi identifikator evidencije
     */
    public void setIdEvidencijaTreninga(Long idEvidencijaTreninga) {
        this.idEvidencijaTreninga = idEvidencijaTreninga;
    }

    /**
     * @return datum od kog vazi evidencija
     */
    public LocalDate getDatumPocetka() {
        return datumPocetka;
    }

    /**
     * Postavlja datumPocetka. Ako je datumKraja vec postavljen, proverava se da
     * datumKraja ne bude pre novog datumPocetka.
     *
     * @param datumPocetka datum, ne sme biti null
     * @throws java.lang.NullPointerException     ako je datumPocetka null
     * @throws java.lang.IllegalArgumentException ako je vec postavljen datumKraja koji je pre datumPocetka
     */
    public void setDatumPocetka(LocalDate datumPocetka) {
        if (datumPocetka == null) {
            throw new NullPointerException("Datum početka ne sme biti null");
        }
        if (datumKraja != null && datumKraja.isBefore(datumPocetka)) {
            throw new IllegalArgumentException("Datum kraja ne sme biti pre datuma početka");
        }
        this.datumPocetka = datumPocetka;
    }

    /**
     * @return datum do kog vazi evidencija
     */
    public LocalDate getDatumKraja() {
        return datumKraja;
    }

    /**
     * Postavlja datumKraja. Ako je datumPocetka vec postavljen, proverava se da
     * novi datumKraja ne bude pre njega.
     *
     * @param datumKraja datum, ne sme biti null
     * @throws java.lang.NullPointerException     ako je datumKraja null
     * @throws java.lang.IllegalArgumentException ako je datumKraja pre vec postavljenog datumPocetka
     */
    public void setDatumKraja(LocalDate datumKraja) {
        if (datumKraja == null) {
            throw new NullPointerException("Datum kraja ne sme biti null");
        }
        if (datumPocetka != null && datumKraja.isBefore(datumPocetka)) {
            throw new IllegalArgumentException("Datum kraja ne sme biti pre datuma početka");
        }
        this.datumKraja = datumKraja;
    }

    /**
     * @return broj odrzanih treninga
     */
    public int getBrojTreninga() {
        return brojTreninga;
    }

    /**
     * Postavlja broj treninga. Obicno se ne poziva rucno, vec preko
     * preracunajProsecnuOcenu.
     *
     * @param brojTreninga broj treninga, ne sme biti negativan
     * @throws java.lang.IllegalArgumentException ako je brojTreninga negativan
     */
    public void setBrojTreninga(int brojTreninga) {
        if (brojTreninga < 0) {
            throw new IllegalArgumentException("Broj treninga ne sme biti negativan");
        }
        this.brojTreninga = brojTreninga;
    }

    /**
     * @return prosecna ocena svih stavki
     */
    public double getProsecnaOcena() {
        return prosecnaOcena;
    }

    /**
     * Postavlja prosecnu ocenu direktno, bez validacije. Obicno se ne poziva
     * rucno, vec preko preracunajProsecnuOcenu.
     *
     * @param prosecnaOcena nova prosecna ocena
     */
    public void setProsecnaOcena(double prosecnaOcena) {
        this.prosecnaOcena = prosecnaOcena;
    }

    /**
     * @return trener koji vodi evidenciju
     */
    public Trener getTrener() {
        return trener;
    }

    /**
     * Postavlja trenera.
     *
     * @param trener trener, ne sme biti null
     * @throws java.lang.NullPointerException ako je trener null
     */
    public void setTrener(Trener trener) {
        if (trener == null) {
            throw new NullPointerException("Trener ne sme biti null");
        }
        this.trener = trener;
    }

    /**
     * @return trkac za kog se vodi evidencija
     */
    public Trkac getTrkac() {
        return trkac;
    }

    /**
     * Postavlja trkaca.
     *
     * @param trkac trkac, ne sme biti null
     * @throws java.lang.NullPointerException ako je trkac null
     */
    public void setTrkac(Trkac trkac) {
        if (trkac == null) {
            throw new NullPointerException("Trkač ne sme biti null");
        }
        this.trkac = trkac;
    }

    /**
     * @return lista stavki evidencije; inicijalizuje se zajedno sa evidencijom
     *         na praznu listu, pa nikad nije null
     */
    public List<StavkaEvidencijeTreninga> getStavke() {
        return stavke;
    }

    /**
     * Postavlja celu listu stavki (zamenjuje postojecu). Za dodavanje pojedinacne
     * stavke koristiti metodu dodajStavku.
     *
     * @param stavke nova lista, ne sme biti null
     * @throws java.lang.NullPointerException ako je lista null
     */
    public void setStavke(List<StavkaEvidencijeTreninga> stavke) {
        if (stavke == null) {
            throw new NullPointerException("Lista stavki ne sme biti null");
        }
        this.stavke = stavke;
    }

    /**
     * Vraca tekstualnu reprezentaciju evidencije.
     */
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

    /**
     * Dve evidencije su jednake ako imaju iste vrednosti svih polja osim liste
     * stavki (id, datumPocetka, datumKraja, brojTreninga, prosecnaOcena, trener, trkac).
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca EvidencijaTreninga sa istim vrednostima polja
     *         false ako je o null, druge klase, ili se neko od polja razlikuje
     */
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

    /**
     * Racuna hash kod na osnovu id-ja, datumPocetka, datumKraja, broja treninga,
     * prosecne ocene, trenera i trkaca.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idEvidencijaTreninga, datumPocetka, datumKraja, brojTreninga, prosecnaOcena, trener, trkac);
    }
}
