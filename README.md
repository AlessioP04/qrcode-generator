# QrGenerator

Generatore di QR Code scritto in Java da zero, senza librerie esterne: l'intera pipeline prevista dallo standard
(codifica dei dati, correzione d'errore Reed-Solomon, posizionamento dei moduli, mascheratura) è implementata a mano.

<p align="center"><img src="docs/example.png" alt="QR code di esempio generato dal progetto" width="200"></p>

## Funzionalità

- Versioni da 1 a 40, codifica in modalità byte
- Livelli di correzione d'errore L, M, Q, H (di default H)
- Codici di correzione Reed-Solomon calcolati tramite aritmetica sul campo di Galois GF(256)
- Valutazione delle 8 maschere con le regole di penalità dello standard
- Esportazione in PNG con scala personalizzabile
- Factory method per i contenuti più comuni: Wi-Fi, email, SMS, numero di telefono, contatto (MECARD)

## Utilizzo

```java
QrCode qr = new QrCode("Hello, world!", ErrorCorrectionLevel.M);
qr.downloadQrCode(10, "qr.png");     // scala 10 px per modulo

QrCode wifi = QrCode.fromWiFi("NomeRete", "password", "WPA");
wifi.downloadQrCode(10, "wifi.png");
```

## Compilazione ed esecuzione

Serve un JDK 11 o superiore. Dalla cartella principale del progetto:

```bash
javac -d bin src/Qr/*.java src/Struct/*.java src/Tables/*.java
java -cp bin Qr.Main
```

Gli esempi in `Main` salvano le immagini nella cartella `src/`.

## Struttura

| Package | Contenuto |
|---|---|
| `Qr` | `QrCode` (API pubblica), `DataGenerator` (codifica dei dati e correzione d'errore), `QrMatrixBuilder` (costruzione della griglia: finder, timing e alignment pattern, format e version information, dati) |
| `Struct` | `BitBuffer` (gestione a livello di bit), `GaloisField` e `Polynomial` (aritmetica per Reed-Solomon), `QrMask` (maschere e penalità) |
| `Tables` | Tabelle costanti dello standard: capacità, blocchi di correzione d'errore, posizioni degli alignment pattern, format e version information |
