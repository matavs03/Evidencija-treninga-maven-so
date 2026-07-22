package rs.ac.bg.fon.evidencijatreninga.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.bg.fon.evidencijatreninga.entity.Trening;

public interface TreningRepository extends JpaRepository<Trening, Long> {
}
