# Moduli - Menaxhimi i Pjeseve Rezerve

## Anetari 3

- Emri dhe mbiemri: Anid Potoku
- ID e studentit: 242573901

## Pershkrimi

Moduli mundeson menaxhimin e pjeseve rezerve
ne sistemin per menaxhimin e serviseve te automjeteve,
duke respektuar arkitekturen shtresore.

## Klasat e implementuara

### Presentation Layer
- PartController

### Business Logic Layer
- PartService
- PjesaRezerve
- PjesaERiparimit

### Data Access Layer
- PjesaRepository
- PjesaERiparimitRepository

## Funksionalitetet

- Regjistrimi dhe shfaqja e pjeseve rezerve.
- Kontrollimi dhe perditesimi i stokut.
- Kontrollimi i disponueshmerise.
- Rezervimi i pjeseve per riparime.
- Regjistrimi i perdorimit te pjeseve.
- Parandalimi i stokut negativ.
- Llogaritja e kostos se pjeseve.
- Anulimi i rezervimeve.

## Integrimi

Moduli eshte integruar ne Main.java si opsioni 3
dhe bashkepunon me modulin e riparimeve.

Metoda merrKostonEPjeseve ofron informacionin
e nevojshem per modulin e faturimit.

## Testimi

Jane realizuar 15 teste ne PartServiceTest.java.
Te gjitha testet kane kaluar me sukses.

## Ruajtja e te dhenave

Te dhenat ruhen ne memorie, sipas implementimit
aktual te sistemit.