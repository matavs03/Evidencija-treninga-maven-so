package rs.ac.bg.fon.evidencijatreninga.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.bg.fon.evidencijatreninga.entity.EvaluacijaTrkaca;

public interface EvaluacijaTrkacaRepository extends JpaRepository<EvaluacijaTrkaca, Long> {

    List<EvaluacijaTrkaca> findByTrkacIdTrkacOrderByDatumEvaluacijeAsc(Long idTrkac);
}
