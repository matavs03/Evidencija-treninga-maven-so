package rs.ac.bg.fon.evidencijatreninga.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajEvaluacijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.IzmeniTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.service.TrkacServis;

@RestController
@RequestMapping("/api/trkaci")
public class TrkacController {

    private final TrkacServis trkacServis;

    public TrkacController(TrkacServis trkacServis) {
        this.trkacServis = trkacServis;
    }

    @PostMapping
    public Trkac kreirajTrkaca(@RequestBody KreirajTrkacaZahtev zahtev) {
        return trkacServis.kreirajTrkaca(zahtev);
    }

    @GetMapping
    public List<Trkac> pretraziTrkace() {
        return trkacServis.pretraziTrkace();
    }

    @PutMapping("/{id}")
    public Trkac izmeniTrkaca(@PathVariable Long id, @RequestBody IzmeniTrkacaZahtev zahtev) {
        return trkacServis.izmeniTrkaca(id, zahtev);
    }

    @PostMapping("/{id}/evaluacije")
    public Trkac dodajEvaluacijuTrkacu(@PathVariable Long id, @RequestBody DodajEvaluacijuZahtev zahtev) {
        return trkacServis.dodajEvaluacijuTrkacu(id, zahtev);
    }
}
