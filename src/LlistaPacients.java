public class LlistaPacients {

    private static final int MAX_PACIENTS = 30;

    private int nElem;
    private Pacient[] llista;

    /**
     * Constructor de la llista de pacients.
     */
    public LlistaPacients() {
        llista = new Pacient[MAX_PACIENTS];
        nElem = 0;
    }

    /**
     * Afegeix un pacient a la primera posicio lliure.
     * @param p pacient que volem afegir
     * @throws SalaPlena si no hi ha espai
     */
    public void afegir(Pacient p) throws SalaPlena {

        if (nElem < llista.length) {
            llista[nElem] = p.copia();
            nElem++;
        } else {
            throw new SalaPlena();
        }
    }

    /**
     * Assigna el grau d'urgencia a un pacient.
     * @param codi codi del pacient
     * @return grau assignat o -1 si no es troba
     */
    public double assignarGrauUrgencia(int codi) {
        int i = 0;

        while (i < nElem && llista[i].getCodi() != codi) {
            i++;
        }

        if (i < nElem) {
            llista[i].assignarGrauUrgencia();
            return llista[i].getGrauUrgencia();
        }

        return -1;
    }

    /**
     * Incrementa el grau d'urgencia de tots els pacients de la llista.
     * @param x : valor a incrementar
     * @throws IllegalArgumentException si x <= 0
     */
    public void incrementarGrauUrgencia(double x){
        if (x>0){
            for (int i=0; i< nElem; i++){
                double aux = llista[i].getGrauUrgencia() + x;
                llista[i].setGrauUrgencia(aux);
            }
        } else {
            throw new IllegalArgumentException("El valor a incrementar ha de ser positiu");
        }
    }

    /** @return dades de tots els pacients de la llista */
    @Override
    public String toString() {
        String resultat = "Pacients a la sala: " + nElem + "\n";

        for (int i = 0; i < nElem; i++) {
            resultat = resultat + llista[i] + "\n";
        }

        return resultat;
    }
}