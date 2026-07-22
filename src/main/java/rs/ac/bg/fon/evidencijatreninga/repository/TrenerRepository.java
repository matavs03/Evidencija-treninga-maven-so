package rs.ac.bg.fon.evidencijatreninga.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.bg.fon.evidencijatreninga.entity.Trener;

public interface TrenerRepository extends JpaRepository<Trener, Long> {

    Optional<Trener> findByUsername(String username);
}
