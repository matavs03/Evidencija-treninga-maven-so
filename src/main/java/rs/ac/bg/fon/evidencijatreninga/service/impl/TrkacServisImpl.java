package rs.ac.bg.fon.evidencijatreninga.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajEvaluacijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.IzmeniTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrkacaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvaluacijaTrkaca;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.NivoFormeRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;
import rs.ac.bg.fon.evidencijatreninga.service.TrkacServis;

@Service
public class TrkacServisImpl implements TrkacServis {

    private final TrkacRepository trkacRepository;
    private final NivoFormeRepository nivoFormeRepository;

    public TrkacServisImpl(TrkacRepository trkacRepository, NivoFormeRepository nivoFormeRepository) {
        this.trkacRepository = trkacRepository;
        this.nivoFormeRepository = nivoFormeRepository;
    }

    @Override
    @Transactional
    public Trkac kreirajTrkaca(KreirajTrkacaZahtev zahtev) {
        NivoForme nivoForme = nivoFormeRepository.findById(zahtev.idNivoForme())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nivo forme ne postoji"));
        Trkac trkac = new Trkac(zahtev.ime(), zahtev.prezime(), zahtev.email(), nivoForme);
        return trkacRepository.save(trkac);
    }

    @Override
    public List<Trkac> pretraziTrkace() {
        return trkacRepository.findAll();
    }

    @Override
    @Transactional
    public Trkac izmeniTrkaca(Long idTrkac, IzmeniTrkacaZahtev zahtev) {
        Trkac trkac = trkacRepository.findById(idTrkac)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trkač ne postoji"));
        NivoForme nivoForme = nivoFormeRepository.findById(zahtev.idNivoForme())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nivo forme ne postoji"));
        trkac.setIme(zahtev.ime());
        trkac.setPrezime(zahtev.prezime());
        trkac.setEmail(zahtev.email());
        trkac.setNivoForme(nivoForme);
        return trkacRepository.save(trkac);
    }

    @Override
    @Transactional
    public Trkac dodajEvaluacijuTrkacu(Long idTrkac, DodajEvaluacijuZahtev zahtev) {
        Trkac trkac = trkacRepository.findById(idTrkac)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trkač ne postoji"));
        trkac.dodajEvaluaciju(new EvaluacijaTrkaca(zahtev.datumEvaluacije(), zahtev.ocena(), zahtev.komentar()));
        return trkacRepository.save(trkac);
    }
}
