package rs.ac.bg.fon.evidencijatreninga.dto;

import java.time.LocalDate;
import java.util.List;

public record KreirajEvidencijuZahtev(
        Long idTrener,
        Long idTrkac,
        LocalDate datumPocetka,
        LocalDate datumKraja,
        List<StavkaZahtev> stavke) {
}
