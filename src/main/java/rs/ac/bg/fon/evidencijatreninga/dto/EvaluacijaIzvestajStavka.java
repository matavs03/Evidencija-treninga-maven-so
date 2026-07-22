package rs.ac.bg.fon.evidencijatreninga.dto;

import java.time.LocalDate;

public record EvaluacijaIzvestajStavka(LocalDate datumEvaluacije, int ocena, String komentar) {
}
