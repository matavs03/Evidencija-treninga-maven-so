package rs.ac.bg.fon.evidencijatreninga.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrenerZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.PrijavaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.service.TrenerServis;

@RestController
@RequestMapping("/api/treneri")
public class TrenerController {

    private final TrenerServis trenerServis;

    public TrenerController(TrenerServis trenerServis) {
        this.trenerServis = trenerServis;
    }

    @PostMapping("/prijava")
    public Trener prijava(@RequestBody PrijavaZahtev zahtev) {
        return trenerServis.prijava(zahtev);
    }

    @PostMapping
    public Trener kreirajTrenera(@RequestBody KreirajTrenerZahtev zahtev) {
        return trenerServis.kreirajTrenera(zahtev);
    }

    @GetMapping
    public List<Trener> pretraziTrenere() {
        return trenerServis.pretraziTrenere();
    }

    @PostMapping("/{id}/sertifikati")
    public Trener dodajSertifikatTreneru(@PathVariable Long id, @RequestBody DodajSertifikatZahtev zahtev) {
        return trenerServis.dodajSertifikatTreneru(id, zahtev);
    }
}
