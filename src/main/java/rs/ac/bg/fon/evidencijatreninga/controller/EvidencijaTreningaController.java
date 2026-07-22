package rs.ac.bg.fon.evidencijatreninga.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajEvidencijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.StavkaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;
import rs.ac.bg.fon.evidencijatreninga.service.EvidencijaTreningaServis;

@RestController
@RequestMapping("/api/evidencije")
public class EvidencijaTreningaController {

    private final EvidencijaTreningaServis evidencijaTreningaServis;

    public EvidencijaTreningaController(EvidencijaTreningaServis evidencijaTreningaServis) {
        this.evidencijaTreningaServis = evidencijaTreningaServis;
    }

    @PostMapping
    public EvidencijaTreninga kreirajEvidenciju(@RequestBody KreirajEvidencijuZahtev zahtev) {
        return evidencijaTreningaServis.kreirajEvidenciju(zahtev);
    }

    @GetMapping
    public List<EvidencijaTreninga> pretraziEvidencije(
            @RequestParam(required = false) Long idTrener,
            @RequestParam(required = false) Long idTrkac) {
        return evidencijaTreningaServis.pretraziEvidencije(idTrener, idTrkac);
    }

    @GetMapping("/{id}")
    public EvidencijaTreninga vratiEvidenciju(@PathVariable Long id) {
        return evidencijaTreningaServis.vratiEvidenciju(id);
    }

    @PostMapping("/{id}/stavke")
    public EvidencijaTreninga dodajStavkuUEvidenciju(@PathVariable Long id, @RequestBody StavkaZahtev zahtev) {
        return evidencijaTreningaServis.dodajStavkuUEvidenciju(id, zahtev);
    }

    @DeleteMapping("/{id}")
    public void obrisiEvidenciju(@PathVariable Long id) {
        evidencijaTreningaServis.obrisiEvidenciju(id);
    }
}
