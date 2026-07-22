package rs.ac.bg.fon.evidencijatreninga.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.bg.fon.evidencijatreninga.entity.EvidencijaTreninga;

public interface EvidencijaTreningaRepository extends JpaRepository<EvidencijaTreninga, Long> {

    List<EvidencijaTreninga> findByTrkacIdTrkac(Long idTrkac);

    List<EvidencijaTreninga> findByTrenerIdTrener(Long idTrener);

    List<EvidencijaTreninga> findByTrkacIdTrkacAndTrenerIdTrener(Long idTrkac, Long idTrener);
}
