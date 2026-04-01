# Java 2 - 7. cvičení v1 - test

<div class="announce" markdown="1">
Téma testu:

- Logování, logování výjimek, efektivita logování
- Lombok
- Record Classes
- enum
- Pattern Matching
- Functional interfaces
- JPA entity a JPA entity s vazbami
- CriteriaQuery

Studijní materiály:

- [Přednášky](https://swi.cs.vsb.cz/jezek/student-information/java2.html) ([prezentace z přednášek](https://swi.cs.vsb.cz/dam/jcr:2b1a9b85-7b3a-4de1-83b4-95453cc070f2/java-2.pdf))
</div>

---

## 1. Inicializace repozitáře

Naklonujte si projekt [vsb-fei-java2-test-cs-v1](https://github.com/marekhanus/vsb-fei-java2-test-cs-v1).

## 2. Implementujte úlohy

Zadání je rozděleno do tří bloků:

- cleaning
- jpa
- travel

Vyhledejte v kódu `TODO:` komentáře a postupujte dle instrukcí ve zdrojovém kódu.

Své řešení můžete ověřit pomocí přiložených unit testů.

### Cleaning

Upravte třídy:

- `lab.cleaning.CleaningBot`
- `lab.cleaning.Shelf`

podle popisu v kódu.

### Jpa

Upravte třídy:

- `lab.jpa.Building`
- `lab.jpa.City`
- `lab.jpa.Country`
- `lab.jpa.ArchitectManager`
- `lab.jpa.JpaConnector`

podle popisu v kódu.

### Travel

Upravte třídy:

- `lab.travel.BoatTicket`
- `lab.travel.CinemaTicket`
- `lab.travel.Person`
- `lab.travel.Ticket`
- `lab.travel.TravelAgency`

podle popisu v kódu.

## 3. Odevzdejte vaše řešení

Nahrajte `pom.xml` a `src/*` do [Kelvinu](https://kelvin.cs.vsb.cz/).

Nenahrávejte složku `target/`. Pro její smazání spusťte `mvn clean`.

V případě nesprávného ohodnocení úlohy mi napište e-mail na `marek.hanus.st@vsb.cz`.
