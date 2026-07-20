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

@Entity
@Table(name = "trener")
public class Trener {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrener;

    private String ime;

    private String prezime;

    @Column(unique = true)
    private String username;

    private String password;

    @OneToMany(mappedBy = "trener", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<TrenerSertifikat> trenerSertifikati = new ArrayList<>();

    public Trener() {
    }

    public Trener(String username, String password, String ime, String prezime) {
        setUsername(username);
        setPassword(password);
        setIme(ime);
        setPrezime(prezime);
    }

    public Long getIdTrener() {
        return idTrener;
    }

    public void setIdTrener(Long idTrener) {
        this.idTrener = idTrener;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        if (ime == null) {
            throw new NullPointerException("Ime ne sme biti null");
        }
        if (ime.isBlank()) {
            throw new IllegalArgumentException("Ime ne sme biti prazno");
        }
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        if (prezime == null) {
            throw new NullPointerException("Prezime ne sme biti null");
        }
        if (prezime.isBlank()) {
            throw new IllegalArgumentException("Prezime ne sme biti prazno");
        }
        this.prezime = prezime;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        if (username == null) {
            throw new NullPointerException("Korisničko ime ne sme biti null");
        }
        if (username.isBlank()) {
            throw new IllegalArgumentException("Korisničko ime ne sme biti prazno");
        }
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        if (password == null) {
            throw new NullPointerException("Lozinka ne sme biti null");
        }
        if (password.isBlank()) {
            throw new IllegalArgumentException("Lozinka ne sme biti prazna");
        }
        this.password = password;
    }

    public List<TrenerSertifikat> getTrenerSertifikati() {
        return trenerSertifikati;
    }

    public void setTrenerSertifikati(List<TrenerSertifikat> trenerSertifikati) {
        if (trenerSertifikati == null) {
            throw new NullPointerException("Lista sertifikata ne sme biti null");
        }
        this.trenerSertifikati = trenerSertifikati;
    }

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

    @Override
    public int hashCode() {
        return Objects.hash(idTrener, username, password, ime, prezime);
    }
}
