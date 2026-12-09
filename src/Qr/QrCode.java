package Qr;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import Qr.DataGenerator.ErrorCorrectionLevel;
import Qr.DataGenerator.Mode;
import Struct.BitBuffer;
import Tables.QrCapacity;

public class QrCode {
    private String text;
    private Mode mode;
    private ErrorCorrectionLevel ecLevel;
    private int version;
    private int size;                   // Numero di moduli su ogni lato (versione 1 = 21x21...)
    private int moduleNumber;          // Numero totale di moduli
    private BitBuffer bitBuffer;        // Data and error bits
    private byte[][] modules;           // Matrice contenente i bit ben disposti (inclusi i bit dei function patterns)
    private int mask;

    // Costruttore principale, richiede testo e tipo di correzione d'errore
    public QrCode (String text, ErrorCorrectionLevel ecLevel) throws IOException{
        this.text = text;
        this.ecLevel = ecLevel;
        InitializeQr();
    }

    // Costruttore semplificato, imposta automaticamente a H la correzione d'errore se non passata come parametro
    public QrCode(String text) throws IOException{
        this(text, ErrorCorrectionLevel.H);
    }

    private void InitializeQr(){
        getInfo();
        BitBuffer dataBitBuffer = DataGenerator.createDataBits(text, version, moduleNumber, mode, ecLevel);
        bitBuffer = DataGenerator.createErrorBits(dataBitBuffer, version, mode, ecLevel);
        QrMatrixBuilder builder = new QrMatrixBuilder(version, ecLevel, bitBuffer);
        modules = builder.createQr();
        mask = builder.getMask();
    }


    private void getInfo(){
        mode = Mode.BYTE;      // Modalità di codifica (Generalmente BYTE MODE)
        version = QrCapacity.findQrVersion(ecLevel, mode, text.length());   // Versione del qrcode calcolata appropriatamente
        size = 21 + (version - 1) * 4;       // Numero di moduli su ogni lato (versione 1 = 21x21...)
        moduleNumber = size*size;          // Numero di moduli totale

        System.out.println("Versione " + version + ", Moduli su ogni lato: " + size + ", Numero totale moduli: " + moduleNumber + ", Lunghezza del testo " + text.length());
        System.out.println("Modalità di codifica: " + mode + ", Modalità di correzione d'errore: " + ecLevel);
    }


    // Scarica il QRCode finale (versione grafica con tutto quanto ben fatto)
    public void downloadQrCode(int scale, String path) throws IOException{
        BufferedImage image = render(scale);
        ImageIO.write(image, "png", new File(path));
    }

    public void downloadQrCode(int scale) throws IOException{
        downloadQrCode(scale, "src/qr.png");
    }

    public void downloadQrCode() throws IOException{
        downloadQrCode(10 , "src/qr.png");
    }


     // Dall'array modules ricava effettivamente il file immagine sottoforma di BufferedImage, per stamparlo si usa il metodo sopra
    private BufferedImage render(int scale) {
        int border = 4;                      // Zona bianca attorno al qrcode(quiet zone, espressa in moduli)
        int size = modules.length;          // Size effettiv qrCode
        int fullSize = size + border * 2;   // Size totale
        int imgSize = fullSize * scale;     // Dimensioni in pixel

        BufferedImage img = new BufferedImage(imgSize, imgSize, BufferedImage.TYPE_INT_RGB);
        Graphics2D g = img.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, imgSize, imgSize);

        g.setColor(Color.BLACK);

        for (int y = 0; y < size; y++) {
            for (int x = 0; x < size; x++) {
                if (modules[y][x] == 1 || modules[y][x] == 3) {

                    int px = (x + border) * scale;  // Non molto efficiente ma almeno è semplice, di volta in volta aggiunge il 
                    int py = (y + border) * scale;  // pixel considerando che va aggiunto il bordo

                    g.fillRect(px, py, scale, scale);
                }
            }
        }

        g.dispose();
        return img;
    }

    public void printModules() {
        for (int row = 0; row < size; row++) {

            for (int col = 0; col < size; col++) {
                System.out.print(modules[row][col] + " ");
            }
            System.out.println(); // nuova riga dopo ogni riga della matrice
        }
        System.out.println();
    }

    public String getText() {
        return text;
    }
    public void printBitBuffer() {
        bitBuffer.printBuffer();
    }
    public int getVersion() {
        return version;
    }
    public int getSize() {
        return size;
    }
    public Mode getMode() {
        return mode;
    }
    public ErrorCorrectionLevel getEcLevel() {
        return ecLevel;
    }
    public int getMask(){
        return mask;
    }

    public static QrCode fromPhoneNumber(String phoneNumber, ErrorCorrectionLevel ecLevel) throws IOException {
        String payload = "tel:" + phoneNumber;
        return new QrCode(payload, ecLevel);
    }

    public static QrCode fromPhoneNumber(String phoneNumber) throws IOException {
        return fromPhoneNumber(phoneNumber, ErrorCorrectionLevel.H);
    }

    public static QrCode fromEmail(String email, String subject, String body, ErrorCorrectionLevel ecLevel) throws IOException {
        StringBuilder payload = new StringBuilder();
        payload.append("mailto:").append(email);

        boolean hasParams = false;

        if (subject != null && !subject.isEmpty()) {
            payload.append("?subject=").append(subject);
            hasParams = true;
        }

        if (body != null && !body.isEmpty()) {
            payload.append(hasParams ? "&" : "?");
            payload.append("body=").append(body);
        }

        return new QrCode(payload.toString(), ecLevel);
    }

    public static QrCode fromEmail(String email, String subject, String body) throws IOException {
        return fromEmail(email, subject, body, ErrorCorrectionLevel.H);
    }
    public static QrCode fromEmail(String email) throws IOException {
        return fromEmail(email, null, null, ErrorCorrectionLevel.H);
    }

    public static QrCode fromSMS(String phoneNumber, String message, ErrorCorrectionLevel ecLevel) throws IOException {
        String payload = "smsto:" + phoneNumber + ":" + (message != null ? message : "");
        return new QrCode(payload, ecLevel);
    }

    public static QrCode fromSMS(String phoneNumber, String message) throws IOException {
        return fromSMS(phoneNumber, message, ErrorCorrectionLevel.H);
    }

    public static QrCode fromWiFi(String ssid, String password, String encryption, ErrorCorrectionLevel ecLevel) throws IOException {
        // encryption: WPA, WEP, oppure "" per rete aperta
        String payload = "WIFI:T:" + encryption + ";S:" + ssid + ";P:" + password + ";;";
        return new QrCode(payload, ecLevel);
    }

    public static QrCode fromWiFi(String ssid, String password, String encryption) throws IOException {
        return fromWiFi(ssid, password, encryption, ErrorCorrectionLevel.H);
    }

    public static QrCode fromContact(String name, String phone, String email, ErrorCorrectionLevel ecLevel) throws IOException {
        StringBuilder payload = new StringBuilder("MECARD:");

        if (name != null) payload.append("N:").append(name).append(";");
        if (phone != null) payload.append("TEL:").append(phone).append(";");
        if (email != null) payload.append("EMAIL:").append(email).append(";");

        payload.append(";");

        return new QrCode(payload.toString(), ecLevel);
    }

    public static QrCode fromContact(String name, String phone, String email) throws IOException {
        return fromContact(name, phone, email, ErrorCorrectionLevel.H);
    }
}
