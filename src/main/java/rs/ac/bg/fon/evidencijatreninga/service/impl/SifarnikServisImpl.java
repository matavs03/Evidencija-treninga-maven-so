package rs.ac.bg.fon.evidencijatreninga.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajNivoFormeZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTreningZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.repository.NivoFormeRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.SertifikatRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TreningRepository;
import rs.ac.bg.fon.evidencijatreninga.service.SifarnikServis;

@Service
public class SifarnikServisImpl implements SifarnikServis {

    private final SertifikatRepository sertifikatRepository;
    private final NivoFormeRepository nivoFormeRepository;
    private final TreningRepository treningRepository;

    public SifarnikServisImpl(SertifikatRepository sertifikatRepository, NivoFormeRepository nivoFormeRepository,
            TreningRepository treningRepository) {
        this.sertifikatRepository = sertifikatRepository;
        this.nivoFormeRepository = nivoFormeRepository;
        this.treningRepository = treningRepository;
    }

    @Override
    public Sertifikat kreirajSertifikat(KreirajSertifikatZahtev zahtev) {
        return sertifikatRepository.save(new Sertifikat(zahtev.naziv(), zahtev.institucija()));
    }

    @Override
    public List<Sertifikat> pretraziSertifikate() {
        return sertifikatRepository.findAll();
    }

    @Override
    public NivoForme kreirajNivoForme(KreirajNivoFormeZahtev zahtev) {
        return nivoFormeRepository.save(new NivoForme(zahtev.opis()));
    }

    @Override
    public List<NivoForme> pretraziNivoeForme() {
        return nivoFormeRepository.findAll();
    }

    @Override
    public Trening kreirajTrening(KreirajTreningZahtev zahtev) {
        return treningRepository.save(new Trening(zahtev.naziv(), zahtev.opis()));
    }

    @Override
    public List<Trening> pretraziTreninge() {
        return treningRepository.findAll();
    }
}
