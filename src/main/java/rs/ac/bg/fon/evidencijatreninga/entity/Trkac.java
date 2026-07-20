package rs.ac.bg.fon.evidencijatreninga.entity;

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
@Table(name = "trkac")
public class Trkac {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idTrkac;

    private String ime;

    private String prezime;

    private String email;

    @ManyToOne
    @JoinColumn(name = "id_nivo_forme")
    private NivoForme nivoForme;

    @OneToMany(mappedBy = "trkac", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<EvaluacijaTrkaca> evaluacije = new ArrayList<>();

    public Trkac() {
    }

    public Trkac(String ime, String prezime, String email, NivoForme nivoForme) {
        setIme(ime);
        setPrezime(prezime);
        setEmail(email);
        setNivoForme(nivoForme);
    }

    public void dodajEvaluaciju(EvaluacijaTrkaca evaluacija) {
        if (evaluacija == null) {
            throw new NullPointerException("Evaluacija ne sme biti null");
        }
        evaluacija.setTrkac(this);
        evaluacije.add(evaluacija);
    }

    public Long getIdTrkac() {
        return idTrkac;
    }

    public void setIdTrkac(Long idTrkac) {
        this.idTrkac = idTrkac;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null) {
            throw new NullPointerException("Email ne sme biti null");
        }
        if (email.isBlank()) {
            throw new IllegalArgumentException("Email ne sme biti prazan");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Email nije ispravnog formata");
        }
        this.email = email;
    }

    public NivoForme getNivoForme() {
        return nivoForme;
    }

    public void setNivoForme(NivoForme nivoForme) {
        if (nivoForme == null) {
            throw new NullPointerException("Nivo forme ne sme biti null");
        }
        this.nivoForme = nivoForme;
    }

    public List<EvaluacijaTrkaca> getEvaluacije() {
        return evaluacije;
    }

    public void setEvaluacije(List<EvaluacijaTrkaca> evaluacije) {
        if (evaluacije == null) {
            throw new NullPointerException("Lista evaluacija ne sme biti null");
        }
        this.evaluacije = evaluacije;
    }

    @Override
    public String toString() {
        return "Trkac{" +
                "idTrkac=" + idTrkac +
                ", ime='" + ime + '\'' +
                ", prezime='" + prezime + '\'' +
                ", email='" + email + '\'' +
                ", nivoForme=" + nivoForme +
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
        Trkac trkac = (Trkac) o;
        return Objects.equals(idTrkac, trkac.idTrkac)
                && Objects.equals(ime, trkac.ime)
                && Objects.equals(prezime, trkac.prezime)
                && Objects.equals(email, trkac.email)
                && Objects.equals(nivoForme, trkac.nivoForme);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idTrkac, ime, prezime, email, nivoForme);
    }
}
