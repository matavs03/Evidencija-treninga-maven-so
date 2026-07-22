package rs.ac.bg.fon.evidencijatreninga.dto;

import java.util.List;

public record IzvestajEvaluacijaTrkacaDto(
        Long idTrkac,
        String imePrezime,
        double prosecnaOcena,
        List<EvaluacijaIzvestajStavka> evaluacije) {
}
