package rs.ac.bg.fon.evidencijatreninga.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajNivoFormeZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTreningZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.service.SifarnikServis;

@RestController
public class SifarnikController {

    private final SifarnikServis sifarnikServis;

    public SifarnikController(SifarnikServis sifarnikServis) {
        this.sifarnikServis = sifarnikServis;
    }

    @PostMapping("/api/sertifikati")
    public Sertifikat kreirajSertifikat(@RequestBody KreirajSertifikatZahtev zahtev) {
        return sifarnikServis.kreirajSertifikat(zahtev);
    }

    @GetMapping("/api/sertifikati")
    public List<Sertifikat> pretraziSertifikate() {
        return sifarnikServis.pretraziSertifikate();
    }

    @PostMapping("/api/nivoi-forme")
    public NivoForme kreirajNivoForme(@RequestBody KreirajNivoFormeZahtev zahtev) {
        return sifarnikServis.kreirajNivoForme(zahtev);
    }

    @GetMapping("/api/nivoi-forme")
    public List<NivoForme> pretraziNivoeForme() {
        return sifarnikServis.pretraziNivoeForme();
    }

    @PostMapping("/api/treninzi")
    public Trening kreirajTrening(@RequestBody KreirajTreningZahtev zahtev) {
        return sifarnikServis.kreirajTrening(zahtev);
    }

    @GetMapping("/api/treninzi")
    public List<Trening> pretraziTreninge() {
        return sifarnikServis.pretraziTreninge();
    }
}
