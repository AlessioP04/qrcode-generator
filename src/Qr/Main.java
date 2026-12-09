package Qr;
/*
Esempi di utilizzo del generatore di QR Code.

La classe principale è QrCode, che genera il qrcode a partire da un solo parametro testuale.
È inoltre possibile, ma non obbligatorio, scegliere il livello di correzione d'errore (di default a H).
QrCode fa uso dei metodi in DataGenerator per generare il BitBuffer contenente i dati codificati e il relativo codice
d'errore, e completa successivamente il lavoro con QrMatrixBuilder, che si occupa di generare la griglia di moduli che sarà
poi convertita nell'immagine finale tramite il metodo downloadQrCode.
*/
import java.io.IOException;

import Qr.DataGenerator.ErrorCorrectionLevel;

public class Main {
    public static void main (String[] args) throws IOException {
        // Testo semplice, con livello di correzione d'errore L
        QrCode qr = new QrCode("Hello, world!", ErrorCorrectionLevel.L);
        qr.downloadQrCode();

        // Connessione a una rete Wi-Fi
        QrCode wifi = QrCode.fromWiFi("NomeRete", "password", "WPA");
        wifi.downloadQrCode(10, "src/wifi.png");

        // Email precompilata
        QrCode email = QrCode.fromEmail("mario.rossi@example.com", "Oggetto", "Testo");
        email.downloadQrCode(10, "src/email.png");
    }
}
