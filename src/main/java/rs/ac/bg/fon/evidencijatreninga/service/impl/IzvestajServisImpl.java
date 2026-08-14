package rs.ac.bg.fon.evidencijatreninga.service.impl;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.ObjectMapper;

import rs.ac.bg.fon.evidencijatreninga.dto.EvaluacijaIzvestajStavka;
import rs.ac.bg.fon.evidencijatreninga.dto.IzvestajEvaluacijaTrkacaDto;
import rs.ac.bg.fon.evidencijatreninga.entity.EvaluacijaTrkaca;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;
import rs.ac.bg.fon.evidencijatreninga.service.IzvestajServis;

@Service
public class IzvestajServisImpl implements IzvestajServis {

    private final TrkacRepository trkacRepository;
    private final ObjectMapper objectMapper;
    private final Path direktorijumIzvestaja;

    public IzvestajServisImpl(TrkacRepository trkacRepository, ObjectMapper objectMapper,
            @Value("${izvestaj.direktorijum:izvestaji}") String direktorijum) {
        this.trkacRepository = trkacRepository;
        this.objectMapper = objectMapper;
        this.direktorijumIzvestaja = Path.of(direktorijum);
    }

    @Override
    public IzvestajEvaluacijaTrkacaDto izveziIzvestaj(Long idTrkac) {
        Trkac trkac = trkacRepository.findById(idTrkac)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Trkač ne postoji"));

        IzvestajEvaluacijaTrkacaDto izvestaj = napraviIzvestaj(trkac);
        try {
            Files.createDirectories(direktorijumIzvestaja);
            objectMapper.writerWithDefaultPrettyPrinter().writeValue(putanjaZaTrkaca(idTrkac).toFile(), izvestaj);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Greška pri upisu izveštaja u JSON fajl", e);
        }
        return izvestaj;
    }

    @Override
    public IzvestajEvaluacijaTrkacaDto ucitajIzvestaj(Long idTrkac) {
        File fajl = putanjaZaTrkaca(idTrkac).toFile();
        if (!fajl.exists()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Izveštaj ne postoji");
        }
        try {
            return objectMapper.readValue(fajl, IzvestajEvaluacijaTrkacaDto.class);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Greška pri čitanju izveštaja iz JSON fajla", e);
        }
    }

    private Path putanjaZaTrkaca(Long idTrkac) {
        return direktorijumIzvestaja.resolve("evaluacije-trkac-" + idTrkac + ".json");
    }

    private IzvestajEvaluacijaTrkacaDto napraviIzvestaj(Trkac trkac) {
        List<EvaluacijaIzvestajStavka> stavke = trkac.getEvaluacije().stream()
                .map(e -> new EvaluacijaIzvestajStavka(e.getDatumEvaluacije(), e.getOcena(), e.getKomentar()))
                .toList();
        double prosek = trkac.getEvaluacije().stream()
                .mapToInt(EvaluacijaTrkaca::getOcena)
                .average()
                .orElse(0);
        return new IzvestajEvaluacijaTrkacaDto(trkac.getIdTrkac(), trkac.getIme() + " " + trkac.getPrezime(), prosek, stavke);
    }
}
