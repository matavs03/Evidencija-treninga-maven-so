package rs.ac.bg.fon.evidencijatreninga.dto;

import java.time.LocalDate;

public record DodajEvaluacijuZahtev(LocalDate datumEvaluacije, int ocena, String komentar) {
}
