package rs.ac.bg.fon.evidencijatreninga.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

/**
 * Trener kluba koji vodi evidencije treninga trkaca. Ima nalog (username/password)
 * preko kog se prijavljuje, i moze imati vise sertifikata.
 *
 * @author matavs03
 */
@Entity
@Table(name = "trener")
public class Trener {

    /** Identifikator trenera u bazi podataka. */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrener;

    /** Ime trenera. */
    private String ime;

    /** Prezime trenera. */
    private String prezime;

    /** Korisnicko ime za prijavu, jedinstveno u bazi. */
    @Column(unique = true)
    private String username;

    /** Lozinka za prijavu. */
    private String password;

    /** Sertifikati koje trener poseduje. */
    @OneToMany(mappedBy = "trener", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<TrenerSertifikat> trenerSertifikati = new ArrayList<>();

    /**
     * Prazan konstruktor, potreban Hibernate-u da napravi instancu pre nego sto
     * ucita podatke iz baze.
     */
    public Trener() {
    }

    /**
     * Pravi novog trenera. Sva polja se postavljaju preko setter-a, tako da
     * validacija uvek prodje, bez obzira da li se objekat pravi ovako ili se
     * kasnije menja preko getter-a/setter-a.
     *
     * @param username korisnicko ime za prijavu, mora biti jedinstveno i ne prazno
     * @param password lozinka za prijavu, ne sme biti prazna
     * @param ime      ime trenera
     * @param prezime  prezime trenera
     * @throws java.lang.NullPointerException     ako je neki od parametara null
     * @throws java.lang.IllegalArgumentException ako je neki od parametara prazan
     */
    public Trener(String username, String password, String ime, String prezime) {
        setUsername(username);
        setPassword(password);
        setIme(ime);
        setPrezime(prezime);
    }

    /**
     * @return id trenera, ili null ako jos nije sacuvan u bazi
     */
    public Long getIdTrener() {
        return idTrener;
    }

    /**
     * @param idTrener novi identifikator trenera
     */
    public void setIdTrener(Long idTrener) {
        this.idTrener = idTrener;
    }

    /**
     * @return ime trenera
     */
    public String getIme() {
        return ime;
    }

    /**
     * Postavlja ime trenera.
     *
     * @param ime ime, ne sme biti null ni prazno
     * @throws java.lang.NullPointerException     ako je ime null
     * @throws java.lang.IllegalArgumentException ako je ime prazan string
     */
    public void setIme(String ime) {
        if (ime == null) {
            throw new NullPointerException("Ime ne sme biti null");
        }
        if (ime.isBlank()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno");
        }
        this.ime = ime;
    }

    /**
     * @return prezime trenera
     */
    public String getPrezime() {
        return prezime;
    }

    /**
     * Postavlja prezime trenera.
     *
     * @param prezime prezime, ne sme biti null ni prazno
     * @throws java.lang.NullPointerException     ako je prezime null
     * @throws java.lang.IllegalArgumentException ako je prezime prazan string
     */
    public void setPrezime(String prezime) {
        if (prezime == null) {
            throw new NullPointerException("Prezime ne sme biti null");
        }
        if (prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno");
        }
        this.prezime = prezime;
    }

    /**
     * @return korisnicko ime za prijavu
     */
    public String getUsername() {
        return username;
    }

    /**
     * Postavlja korisnicko ime.
     *
     * @param username korisnicko ime, ne sme biti null ni prazno
     * @throws java.lang.NullPointerException     ako je username null
     * @throws java.lang.IllegalArgumentException ako je username prazan
     */
    public void setUsername(String username) {
        if (username == null) {
            throw new NullPointerException("Korisničko ime ne sme biti null");
        }
        if (username.isBlank()) {
            throw new IllegalArgumentException("Korisničko ime ne sme biti prazno");
        }
        this.username = username;
    }

    /**
     * @return lozinka za prijavu
     */
    public String getPassword() {
        return password;
    }

    /**
     * Postavlja lozinku.
     *
     * @param password lozinka, ne sme biti null ni prazna
     * @throws java.lang.NullPointerException     ako je password null
     * @throws java.lang.IllegalArgumentException ako je password prazan
     */
    public void setPassword(String password) {
        if (password == null) {
            throw new NullPointerException("Lozinka ne sme biti null");
        }
        if (password.isBlank()) {
            throw new IllegalArgumentException("Lozinka ne sme biti prazna");
        }
        this.password = password;
    }

    /**
     * @return lista sertifikata koje trener ima inicijalizuje se zajedno sa
     *         trenerom na praznu listu, pa nikad nije null
     */
    public List<TrenerSertifikat> getTrenerSertifikati() {
        return trenerSertifikati;
    }

    /**
     * Postavlja celu listu sertifikata (zamenjuje postojecu).
     *
     * @param trenerSertifikati nova lista, ne sme biti null
     * @throws java.lang.NullPointerException ako je lista null
     */
    public void setTrenerSertifikati(List<TrenerSertifikat> trenerSertifikati) {
        if (trenerSertifikati == null) {
            throw new NullPointerException("Lista sertifikata ne sme biti null");
        }
        this.trenerSertifikati = trenerSertifikati;
    }

    /**
     * Vraca tekstualnu reprezentaciju trenera.
     */
    @Override
    public String toString() {
        return "Trener{" +
                "idTrener=" + idTrener +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                '}';
    }

    /**
     * Dva trenera su jednaka ako imaju iste vrednosti svih polja (id, username,
     * password, ime, prezime). Lista sertifikata se ne poredi.
     *
     * @param o objekat sa kojim se poredi
     * @return true ako je o isti objekat ili instanca Trener-a sa istim vrednostima polja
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
        Trener trener = (Trener) o;
        return Objects.equals(idTrener, trener.idTrener)
                && Objects.equals(username, trener.username)
                && Objects.equals(password, trener.password)
                && Objects.equals(ime, trener.ime)
                && Objects.equals(prezime, trener.prezime);
    }

    /**
     * Racuna hash kod na osnovu id-ja, username-a, password-a, imena i prezimena.
     */
    @Override
    public int hashCode() {
        return Objects.hash(idTrener, username, password, ime, prezime);
    }
}
