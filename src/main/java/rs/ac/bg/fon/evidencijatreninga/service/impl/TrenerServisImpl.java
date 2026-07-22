package rs.ac.bg.fon.evidencijatreninga.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import rs.ac.bg.fon.evidencijatreninga.dto.DodajSertifikatZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.KreirajTrenerZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.PrijavaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.entity.TrenerSertifikat;
import rs.ac.bg.fon.evidencijatreninga.repository.SertifikatRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrenerRepository;
import rs.ac.bg.fon.evidencijatreninga.service.TrenerServis;

@Service
public class TrenerServisImpl implements TrenerServis {

    private final TrenerRepository trenerRepository;
    private final SertifikatRepository sertifikatRepository;

    public TrenerServisImpl(TrenerRepository trenerRepository, SertifikatRepository sertifikatRepository) {
        this.trenerRepository = trenerRepository;
        this.sertifikatRepository = sertifikatRepository;
    }

    @Override
    public Trener prijava(PrijavaZahtev zahtev) {
        Trener trener = trenerRepository.findByUsername(zahtev.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Pogrešno korisničko ime ili lozinka"));
        if (!trener.getPassword().equals(zahtev.password())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Pogrešno korisničko ime ili lozinka");
        }
        return trener;
    }

    @Override
    @Transactional
    public Trener kreirajTrenera(KreirajTrenerZahtev zahtev) {
        if (trenerRepository.findByUsername(zahtev.username()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Korisničko ime je već zauzeto");
        }
        Trener trener = new Trener(zahtev.username(), zahtev.password(), zahtev.ime(), zahtev.prezime());
        return trenerRepository.save(trener);
    }

    @Override
    public List<Trener> pretraziTrenere() {
        return trenerRepository.findAll();
    }

    @Override
    @Transactional
    public Trener dodajSertifikatTreneru(Long idTrener, DodajSertifikatZahtev zahtev) {
        Trener trener = trenerRepository.findById(idTrener)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trener ne postoji"));
        Sertifikat sertifikat = sertifikatRepository.findById(zahtev.idSertifikat())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Sertifikat ne postoji"));
        trener.getTrenerSertifikati().add(new TrenerSertifikat(zahtev.datumIzdavanja(), trener, sertifikat));
        return trenerRepository.save(trener);
    }
}
