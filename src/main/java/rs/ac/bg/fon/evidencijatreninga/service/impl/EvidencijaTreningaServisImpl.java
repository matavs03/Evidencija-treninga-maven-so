package rs.ac.bg.fon.evidencijatreninga.service.impl;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import rs.ac.bg.fon.evidencijatreninga.dto.KreirajEvidencijuZahtev;
import rs.ac.bg.fon.evidencijatreninga.dto.StavkaZahtev;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.StavkaEvidencijeTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.EvidencijaTreningaRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrenerRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TreningRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;
import rs.ac.bg.fon.evidencijatreninga.service.EvidencijaTreningaServis;

@Service
public class EvidencijaTreningaServisImpl implements EvidencijaTreningaServis {

    private final EvidencijaTreningaRepository evidencijaTreningaRepository;
    private final TrenerRepository trenerRepository;
    private final TrkacRepository trkacRepository;
    private final TreningRepository treningRepository;

    public EvidencijaTreningaServisImpl(EvidencijaTreningaRepository evidencijaTreningaRepository,
            TrenerRepository trenerRepository, TrkacRepository trkacRepository, TreningRepository treningRepository) {
        this.evidencijaTreningaRepository = evidencijaTreningaRepository;
        this.trenerRepository = trenerRepository;
        this.trkacRepository = trkacRepository;
        this.treningRepository = treningRepository;
    }

    @Override
    @Transactional
    public EvidencijaTreninga kreirajEvidenciju(KreirajEvidencijuZahtev zahtev) {
        if (zahtev.stavke() == null || zahtev.stavke().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Evidencija mora imati bar jednu stavku");
        }
        Trener trener = trenerRepository.findById(zahtev.idTrener())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trener ne postoji"));
        Trkac trkac = trkacRepository.findById(zahtev.idTrkac())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trkač ne postoji"));

        EvidencijaTreninga evidencija = new EvidencijaTreninga(zahtev.datumPocetka(), zahtev.datumKraja(), trener, trkac);

        for (StavkaZahtev stavkaZahtev : zahtev.stavke()) {
            Trening trening = treningRepository.findById(stavkaZahtev.idTrening())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trening ne postoji"));
            evidencija.dodajStavku(new StavkaEvidencijeTreninga(stavkaZahtev.rb(), stavkaZahtev.datumPrisustva(),
                    stavkaZahtev.ocena(), trening));
        }
        evidencija.preracunajProsecnuOcenu();
        return evidencijaTreningaRepository.save(evidencija);
    }

    @Override
    public List<EvidencijaTreninga> pretraziEvidencije(Long idTrener, Long idTrkac) {
        if (idTrener != null && idTrkac != null) {
            return evidencijaTreningaRepository.findByTrkacIdTrkacAndTrenerIdTrener(idTrkac, idTrener);
        }
        if (idTrener != null) {
            return evidencijaTreningaRepository.findByTrenerIdTrener(idTrener);
        }
        if (idTrkac != null) {
            return evidencijaTreningaRepository.findByTrkacIdTrkac(idTrkac);
        }
        return evidencijaTreningaRepository.findAll();
    }

    @Override
    public EvidencijaTreninga vratiEvidenciju(Long id) {
        return evidencijaTreningaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evidencija ne postoji"));
    }

    @Override
    @Transactional
    public EvidencijaTreninga dodajStavkuUEvidenciju(Long id, StavkaZahtev zahtev) {
        EvidencijaTreninga evidencija = evidencijaTreningaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Evidencija ne postoji"));
        Trening trening = treningRepository.findById(zahtev.idTrening())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trening ne postoji"));
        evidencija.dodajStavku(new StavkaEvidencijeTreninga(zahtev.rb(), zahtev.datumPrisustva(), zahtev.ocena(), trening));
        evidencija.preracunajProsecnuOcenu();
        return evidencijaTreningaRepository.save(evidencija);
    }

    @Override
    @Transactional
    public void obrisiEvidenciju(Long id) {
        if (!evidencijaTreningaRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Evidencija ne postoji");
        }
        evidencijaTreningaRepository.deleteById(id);
    }
}
