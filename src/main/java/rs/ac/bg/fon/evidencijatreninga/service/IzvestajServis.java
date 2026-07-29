package rs.ac.bg.fon.evidencijatreninga.service;

import rs.ac.bg.fon.evidencijatreninga.dto.IzvestajEvaluacijaTrkacaDto;

public interface IzvestajServis {

    IzvestajEvaluacijaTrkacaDto izvezIzvestaj(Long idTrkac);

    IzvestajEvaluacijaTrkacaDto ucitajIzvestaj(Long idTrkac);
}
