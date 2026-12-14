public class Cardiologia extends Pacient {

    private int minutsSimptomes;

    /**
     * Constructor de cardiologia.
     * @param codi codi del pacient
     * @param nom nom del pacient
     * @param edat edat del pacient
     * @param alergia alergies a medicaments
     * @param minutsSimptomes minuts des de l'inici dels simptomes
     */
    public Cardiologia(int codi, String nom, int edat,
                       boolean alergia, int minutsSimptomes) {

        super(codi, nom, edat, alergia);
        this.minutsSimptomes = minutsSimptomes;
    }

    public int getMinutsSimptomes() {
        return minutsSimptomes;
    }

    /** @return grau d'urgencia calculat */
    @Override
    public double calcularGrauUrgencia() {
        return super.calcularGrauUrgencia()
                + (minutsSimptomes / 5) * 0.1;
    }

    /** @return copia del pacient */
    @Override
    public Pacient copia() {
        Cardiologia p = new Cardiologia(getCodi(), getNom(),
                getEdat(), getAlergia(), minutsSimptomes);

        p.setGrauUrgencia(getGrauUrgencia());

        return p;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return "Cardiologia: " + super.toString()
                + " Minuts simptomes: " + minutsSimptomes;
    }
}