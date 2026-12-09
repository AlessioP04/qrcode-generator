package Struct;

/*
Per la generazione del codice d'errore si utilizza la divisione tra polinomi. I polinomi utilizzati hanno coefficienti definiti
nel dominio di Galois quindi devono stare nel range 0-255. Per fare ciò le operazioni di somma e moltiplicazione vengono svolte
richiamando gli opportuni metodi della classe GaloisField. La somma, per esempio, diventa xor,  e in questo campo è uguale
alla differenza. L'operazione di divisione tra polinomi è sviluppata seguendo le regole matematiche classiche, con la 
differenza appena descritta, ovvero le operazioni di prodotto e somma sono sviluppate in maniera particolare.
Si può visualizzare il polinomio "reale" tramite il metodo printPolynomial, altrimenti è possibile visualizzare la sua 
rappresentazione nel dominio di Galois tramite il metodo printGaloisPolynomial
*/
public class Polynomial {
    private int[] coef;
    private int deg;

    public Polynomial(int[] coef){
        deg = coef.length - 1;
        this.coef = new int[deg + 1];
        System.arraycopy(coef, 0, this.coef, 0, coef.length);
    }

    // MESSAGE POLYNOMIAL Costruzione basata su bitBuffer che si suppone avere ottetto completo 
    public Polynomial(BitBuffer bitBuffer){
        deg = bitBuffer.getBitLength() / 8 -1;
        this.coef = new int[deg + 1];
        for(int i = 0; i <= deg; i++){
            this.coef[i] = (int)bitBuffer.getBuffer()[i] & 0xff;
        }
    }

    // GENERATOR POLYNOMIAL Costruzione del polinomio generatore (divisore) che necessita solo il grado
    public Polynomial(int deg){
        if (deg < 7)
            throw new IllegalArgumentException();
        Polynomial output = new Polynomial(new int[]{1, GaloisField.EXP[0]}); 
        for (int i = 1; i < deg; i++){
            output.timesWithPoly(new Polynomial(new int[]{1, GaloisField.EXP[i]}));
        }
        coef = output.getCoef();
        this.deg = deg;
    }

    // Nella logica di moltiplicazione implementiamo il Galois Field
    public void timesWithPoly (Polynomial pol){
        int newDeg = pol.getDeg() + this.deg;
        int[] newCoef = new int[newDeg + 1];
        for( int i = 0; i <= this.deg; i++ )
            for( int j = 0; j <= pol.deg; j++ )
                newCoef[i+j] ^= (GaloisField.multiply(this.coef[i], pol.coef[j]));
        deg = newDeg;
        coef = newCoef;
    }

    // Moltiplicazione per uno scalare, usata nella divisione
    public Polynomial times(int value) {

        int[] newCoef = new int[this.deg + 1];

        for (int i = 0; i <= this.deg; i++) {
            newCoef[i] = GaloisField.multiply(this.coef[i], value);
        }

        return new Polynomial(newCoef);
    }

    // Aumenta il grado del polinomio di un valore pari ad augment (moltiplicandolo per x^augment)
    public void augmentDeg(int augment){
        int[] coef = new int[augment + 1];
        for (int i = 1; i < augment + 1; i++){
            coef[i] = 0;
        }
        coef[0] = 1;
        Polynomial pol = new Polynomial(coef);
        timesWithPoly(pol);
    }

    // Riduce il grado del polinomio di un valore pari a reduce (diminuisce deg e toglie coeff[0], coeff[1] ...)
    public void reduceDeg(int reduce){
        deg = deg-reduce;
    }

    // Compatta il polinomio diminuendone il grado di 1 se il coefficiente di grado massimo è pari a zero
    public void compactPolynomial(){
        for (int i = 0; i < deg; i++){
            coef[i] = coef[i+1];
        }
        deg -= 1;
    }

    // La divisione è quella classica, ma viene effettuata nel dominio di Galois e restituisce solo il resto
    // Si suppone che chi lo chiama sia il message, che si fa dividere da generator. Vengono fatte inoltre considerazioni speciali
    // tipo che non si divide fino alla fine ma solo per un certo numero di "step"
    public Polynomial divide(Polynomial generator){
        Polynomial messageCopy = copy();
        Polynomial generatorCopy = generator.copy();
        int step = deg + 1; // Il numero di operazioni da fare è pari al grado del polinomio messaggio + 1
        int finalDeg = generator.getDeg(); // Il grado del polinomio finale (il resto) è uguale al grado del generatore
        messageCopy.augmentDeg(finalDeg);   // Aumento il grado per motivi matematici
        generatorCopy.augmentDeg(deg);      // Il grado del generator va portato allo stesso valore
        for (int i = 0; i < step; i++){
            Polynomial toXorPolynomial = generatorCopy.times(messageCopy.getCoef()[0]);
            messageCopy.add(toXorPolynomial);
            messageCopy.compactPolynomial();
            generatorCopy.reduceDeg(1);
        }
        return messageCopy;
    }

    // L'add corrisponde allo xor (e tra l'altro è uguale al sub se dovesse servire)
    public void add(Polynomial pol){
        int newDeg = Math.max(this.deg, pol.deg);
        int[] newCoef = new int[newDeg + 1];

        for(int i = 0; i <= newDeg; i++){
            int a = (i <= this.deg) ? this.coef[i] : 0;
            int b = (i <= pol.deg) ? pol.coef[i] : 0;

            newCoef[i] = a ^ b;
        }

        deg = newDeg;
        coef = newCoef;
    }

    public void printPolynomial(){
        System.out.print("Polinomio: ");
        for (int i = deg; i >= 0; i--){
            if(coef[deg-i] > 0)
                System.out.print("+" + coef[deg-i] + "x^" + i + " ");
            else if (coef[deg-i] < 0)
                System.out.print(coef[deg-i] + "x^" + i + " ");
        }
        System.out.println();
    }

    // Stampa il polinomio con gli esponenti di Galois
    public void printGaloisPolynomial(){
        System.out.print("Polinomio: ");
        for (int i = deg; i >= 0; i--){
            if(coef[deg-i] > 0)
                System.out.print("+" + GaloisField.LOG[coef[deg-i]] + "x^" + i + " ");
            else if (coef[deg-i] < 0)
                System.out.print(GaloisField.LOG[coef[deg-i]] + "x^" + i + " ");
        }
        System.out.println();
    }

    public Polynomial copy() {
        Polynomial p = new Polynomial(new int[this.coef.length]);

        for(int i = 0; i < this.coef.length; i++){
            p.coef[i] = this.coef[i];
        }

        return p;
    }

    public int[] getCoef(){
        return coef;
    }

    public int getDeg(){
        return deg;
    }



}