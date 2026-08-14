package rs.ac.bg.fon.evidencijatreninga.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rs.ac.bg.fon.evidencijatreninga.dto.IzvestajEvaluacijaTrkacaDto;
import rs.ac.bg.fon.evidencijatreninga.service.IzvestajServis;

@RestController
@RequestMapping("/api/trkaci/{idTrkac}/izvestaj")
public class IzvestajController {

    private final IzvestajServis izvestajServis;

    public IzvestajController(IzvestajServis izvestajServis) {
        this.izvestajServis = izvestajServis;
    }

    @PostMapping
    public IzvestajEvaluacijaTrkacaDto izvezIzvestaj(@PathVariable Long idTrkac) {
        return izvestajServis.izveziIzvestaj(idTrkac);
    }

    @GetMapping
    public IzvestajEvaluacijaTrkacaDto ucitajIzvestaj(@PathVariable Long idTrkac) {
        return izvestajServis.ucitajIzvestaj(idTrkac);
    }
}
