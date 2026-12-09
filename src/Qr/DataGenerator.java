package Qr;
import java.nio.charset.StandardCharsets;
import java.util.Map;

import Struct.BitBuffer;
import Tables.CharCountIndicator;
import Tables.EcTables;
import Tables.QrRemainderBits;

public class DataGenerator{
    
    public enum ErrorCorrectionLevel {
        L, M, Q, H
    }

    public enum Mode {
        NUMERIC,
        ALPHANUMERIC,
        BYTE,
        KANJI
    }

    public static Map<Mode, Integer> modeIndicator = Map.of(
        Mode.NUMERIC, 1,
        Mode.ALPHANUMERIC, 2,
        Mode.BYTE, 4,
        Mode.KANJI, 8
    );

    public static BitBuffer createDataBits(String text, int version, int moduleNumber, Mode mode, ErrorCorrectionLevel ecLevel){
        // Creo il buffer che conterrà tutti i bit
        BitBuffer bitBuffer = new BitBuffer(moduleNumber);
            
        // Inserisco il mode indicator
        bitBuffer.appendBits(modeIndicator.get(mode), 4);

        // Inserisco il Char Count Indicator
        int charCountIndicator = CharCountIndicator.getCharCountIndicator(version, mode);
        bitBuffer.appendBits(text.length(), charCountIndicator);

        System.out.println("Mode Indicator Len: " + modeIndicator.get(mode) + ", CharCountIndicator Len: " + charCountIndicator);
        

        // Inserisco la stringa encoded
        byte[] encoded = String.valueOf(text).getBytes(StandardCharsets.ISO_8859_1);
        for(byte b: encoded){
            bitBuffer.appendBits(b, 8);
        }
        
        // Calcolo il numero totale di bit richiesti dal qrcode in uso. DOVRO' RIEMPIRE QUESTO SPAZIO
        int totalNumberOfBits = EcTables.getTotalNumberDataCodewords(version, ecLevel) * 8;
        // Aggiungo un terminator di 0: si possono aggiungere fino a quattro 0, ma solo se c'è spazio, altrimenti meno
        int terminatorLen = Math.min (4, totalNumberOfBits - bitBuffer.getBitLength());
        bitBuffer.appendBits(0, terminatorLen);
        // Se non ho un ottetto completo, lo completo
        bitBuffer.padTo8();
        // Aggiungo una sequenza di bit (corrispondente a 236 e 17) per riempire lo spazio (se ce n'è ancora)
        int bitLeft = totalNumberOfBits - bitBuffer.getBitLength();    // Bit ancora rimanenti
        int byteLeft = bitLeft / 8;     // Byte rimasti
        // Finchè ci sono almeno 2 byte aggiungi 236 e 17
        while(byteLeft > 1){
            bitBuffer.appendBits(236, 8);
            bitBuffer.appendBits(17, 8);
            byteLeft -= 2;
        }
        // Alla fine, se ho ancora un byte aggiungo un'ultima volta 236, altrimenti sto apposto
        if (byteLeft == 1){
            bitBuffer.appendBits(236, 8);
        }
        return bitBuffer;
    }

    public static BitBuffer createErrorBits(BitBuffer dataBitBuffer, int version, Mode mode, ErrorCorrectionLevel ecLevel){
        int[] ecRow = EcTables.getRow(version, ecLevel);
        // La creazione del codice di errore è complessa: il bitBuffer finora creato va diviso in due gruppi e ogni gruppo in blocchi
        // Il codice d'errore va generato per ciascun blocco. Tutta la gestione è lasciata in mano alla classe bitBuffer
        dataBitBuffer.createErrorBlocks(ecRow[0], ecRow[1], ecRow[2], ecRow[3], ecRow[4]);      
        
        // Dopo aver creato il codice d'errore per ogni blocco distribuito correttamente tramite il metodo interleaving. Per comodità il risultato viene memorizzato in un nuovo dataBitBuffer
        BitBuffer bitBufferRiordinato = dataBitBuffer.interleave(ecRow[0], ecRow[1], ecRow[2], ecRow[3], ecRow[4]);
        // Add Remainder bits, bits necessari per il totale completamento in alcune versioni
        bitBufferRiordinato.appendBits(0, QrRemainderBits.get(version));
        return bitBufferRiordinato;
    }
}
