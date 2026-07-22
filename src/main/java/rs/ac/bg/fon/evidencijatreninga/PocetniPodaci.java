package rs.ac.bg.fon.evidencijatreninga;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import rs.ac.bg.fon.evidencijatreninga.entity.EvaluacijaTrkaca;
import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.NivoForme;
import rs.ac.bg.fon.evidencijatreninga.entity.Sertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.StavkaEvidencijeTreninga;
import rs.ac.bg.fon.evidencijatreninga.entity.Trener;
import rs.ac.bg.fon.evidencijatreninga.entity.TrenerSertifikat;
import rs.ac.bg.fon.evidencijatreninga.entity.Trening;
import rs.ac.bg.fon.evidencijatreninga.entity.Trkac;
import rs.ac.bg.fon.evidencijatreninga.repository.EvidencijaTreningaRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.NivoFormeRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.SertifikatRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrenerRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TreningRepository;
import rs.ac.bg.fon.evidencijatreninga.repository.TrkacRepository;

@Component
public class PocetniPodaci implements CommandLineRunner {

    private final NivoFormeRepository nivoFormeRepository;
    private final TrenerRepository trenerRepository;
    private final SertifikatRepository sertifikatRepository;
    private final TreningRepository treningRepository;
    private final TrkacRepository trkacRepository;
    private final EvidencijaTreningaRepository evidencijaTreningaRepository;

    public PocetniPodaci(NivoFormeRepository nivoFormeRepository, TrenerRepository trenerRepository,
            SertifikatRepository sertifikatRepository, TreningRepository treningRepository,
            TrkacRepository trkacRepository, EvidencijaTreningaRepository evidencijaTreningaRepository) {
        this.nivoFormeRepository = nivoFormeRepository;
        this.trenerRepository = trenerRepository;
        this.sertifikatRepository = sertifikatRepository;
        this.treningRepository = treningRepository;
        this.trkacRepository = trkacRepository;
        this.evidencijaTreningaRepository = evidencijaTreningaRepository;
    }

    @Override
    public void run(String... args) {
        if (nivoFormeRepository.count() > 0) {
            return;
        }

        NivoForme pocetnik = nivoFormeRepository.save(new NivoForme("Početnik"));
        NivoForme rekreativac = nivoFormeRepository.save(new NivoForme("Rekreativac"));
        nivoFormeRepository.save(new NivoForme("Napredni"));

        Trener marko = new Trener("marko", "marko123", "Marko", "Marković");
        Trener jelena = new Trener("jelena", "jelena123", "Jelena", "Jelić");

        Sertifikat trenerAtletike = sertifikatRepository.save(new Sertifikat("Trener atletike", "Atletski savez Srbije"));
        Sertifikat licencaTrenera = sertifikatRepository.save(new Sertifikat("Licenca trenera", "Sportski savez Beograda"));
        sertifikatRepository.save(new Sertifikat("Prva pomoć u sportu", "Crveni krst"));

        marko.getTrenerSertifikati().add(new TrenerSertifikat(LocalDate.of(2020, 6, 15), marko, trenerAtletike));
        jelena.getTrenerSertifikati().add(new TrenerSertifikat(LocalDate.of(2019, 9, 10), jelena, licencaTrenera));

        marko = trenerRepository.save(marko);
        jelena = trenerRepository.save(jelena);

        Trening intervalTrening = treningRepository.save(new Trening("Intervalni trening", "Naizmenično brzo i sporo trčanje"));
        Trening dugaDeonica = treningRepository.save(new Trening("Duga deonica", "Trčanje umerenim tempom na duže staze"));
        treningRepository.save(new Trening("Trening snage", "Vežbe za jačanje mišića nogu i trupa"));

        Trkac ana = trkacRepository.save(new Trkac("Ana", "Anić", "ana.anic@example.com", pocetnik));
        Trkac petar = trkacRepository.save(new Trkac("Petar", "Petrović", "petar.petrovic@example.com", rekreativac));
        trkacRepository.save(new Trkac("Milica", "Milić", "milica.milic@example.com", rekreativac));

        ana.dodajEvaluaciju(new EvaluacijaTrkaca(LocalDate.of(2026, 1, 5), 3, "Solidan početak"));
        ana.dodajEvaluaciju(new EvaluacijaTrkaca(LocalDate.of(2026, 2, 5), 4, "Vidljiv napredak u izdržljivosti"));
        trkacRepository.save(ana);

        EvidencijaTreninga evidencijaAna = new EvidencijaTreninga(
                LocalDate.of(2026, 1, 10), LocalDate.of(2026, 2, 10), marko, ana);
        evidencijaAna.dodajStavku(new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 1, 12), 4, intervalTrening));
        evidencijaAna.dodajStavku(new StavkaEvidencijeTreninga(2, LocalDate.of(2026, 1, 19), 5, dugaDeonica));
        evidencijaAna.dodajStavku(new StavkaEvidencijeTreninga(3, LocalDate.of(2026, 1, 26), 4, dugaDeonica));
        evidencijaAna.preracunajProsecnuOcenu();
        evidencijaTreningaRepository.save(evidencijaAna);

        EvidencijaTreninga evidencijaPetar = new EvidencijaTreninga(
                LocalDate.of(2026, 2, 1), LocalDate.of(2026, 3, 1), jelena, petar);
        evidencijaPetar.dodajStavku(new StavkaEvidencijeTreninga(1, LocalDate.of(2026, 2, 3), 3, intervalTrening));
        evidencijaPetar.dodajStavku(new StavkaEvidencijeTreninga(2, LocalDate.of(2026, 2, 10), 4, dugaDeonica));
        evidencijaPetar.preracunajProsecnuOcenu();
        evidencijaTreningaRepository.save(evidencijaPetar);
    }
}
