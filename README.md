# Evidencija treninga

Projektni rad iz predmeta **Softverski alati** (Fakultet organizacionih nauka). Aplikacija
predstavlja Spring Boot REST servis za evidenciju treninga trkačkog kluba - vođenje evidencija
treninga, praćenje sertifikata trenera i evaluacija napretka trkača kroz vreme.

Aplikacija je nastala prebacivanjem projekta `run-club-activity-tracker-server-client` (Ant,
klijent/server sa Swing GUI-jem) u Maven projekat, uz dodavanje tehnologija i zahteva sa časa
(JUnit, javaDoc, JSON, Git grane/tagovi).

## Domenski model

- **Trener** - vodi evidencije treninga, ima nalog (username/password) i sertifikate
- **Sertifikat** - sertifikat koji trener može posedovati
- **TrenerSertifikat** - asocijativna klasa (Trener ↔ Sertifikat) sa datumom izdavanja
- **Trkač** - član kluba, ima nivo forme i evaluacije
- **NivoForme** - trenutni nivo forme trkača (Početnik, Rekreativac, Napredni...)
- **EvaluacijaTrkača** - ocena trkača na određeni datum, prati napredak kroz vreme
- **Trening** - vrsta treninga (intervalni trening, duga deonica...)
- **EvidencijaTreninga** - evidencija koju trener vodi za jednog trkača u periodu
- **StavkaEvidencijeTreninga** - pojedinačan odrađen trening u okviru evidencije (slaba klasa)

## Tehnologije

- Java 21, Maven
- Spring Boot (Web, Data JPA, Validation)
- MySQL
- JUnit Jupiter + Mockito
- Jackson (JSON serijalizacija REST odgovora i perzistencija izveštaja u JSON fajlove)
- javaDoc

## Pokretanje

```
mvn spring-boot:run
```

Aplikacija pri prvom pokretanju (prazna baza) učitava početne podatke (`PocetniPodaci`).
Baza se konfiguriše u `src/main/resources/application.properties`.

## Testiranje i dokumentacija

```
mvn test              # JUnit testovi za sve domenske klase i servise
mvn javadoc:javadoc    # generisanje javaDoc dokumentacije
```

## JSON izveštaj

Pored REST odgovora (JSON preko Jackson-a), aplikacija ume i da izveze/učita izveštaj o
evaluacijama trkača direktno u/iz JSON fajla na disku (`IzvestajServis`,
`POST` i `GET /api/trkaci/{idTrkac}/izvestaj`), nezavisno od baze podataka.

## Git

Projekat je rađen po granama (`feature/domenski-model`, `testiranje`, `dokumentovanje`,
`feature/json-izvestaj`), mergovanim u `master`, uz tagovane verzije (`1.0.0`, `1.0.1`,
`1.0.2`, `1.1.0`).
