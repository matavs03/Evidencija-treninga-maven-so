package rs.ac.bg.fon.evidencijatreninga.dto;

import java.time.LocalDate;

public record StavkaZahtev(int rb, LocalDate datumPrisustva, int ocena, Long idTrening) {
}
