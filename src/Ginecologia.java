public class Ginecologia extends Pacient {

    private boolean primerFill;
    private boolean diabetisGestacional;

    /**
     * Constructor de ginecologia.
     * @param codi codi del pacient
     * @param nom nom del pacient
     * @param edat edat del pacient
     * @param alergia alergies a medicaments
     * @param primerFill indica si es el primer fill
     * @param diabetisGestacional indica si te diabetis gestacional
     */
    public Ginecologia(int codi, String nom, int edat,
                       boolean alergia, boolean primerFill,
                       boolean diabetisGestacional) {

        super(codi, nom, edat, alergia);
        this.primerFill = primerFill;
        this.diabetisGestacional = diabetisGestacional;
    }

    public boolean getDiabetisGestacional() {
        return diabetisGestacional;
    }

    /** @return grau d'urgencia calculat */
    @Override
    public double calcularGrauUrgencia() {
        double grau = super.calcularGrauUrgencia();

        if (primerFill)
            grau = grau + 0.3;

        if (diabetisGestacional)
            grau = grau + 0.5;

        return grau;
    }

    /** @return copia del pacient */
    @Override
    public Pacient copia() {
        Ginecologia p = new Ginecologia(getCodi(), getNom(),
                getEdat(), getAlergia(), primerFill,
                diabetisGestacional);

        p.setGrauUrgencia(getGrauUrgencia());

        return p;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return "Ginecologia: " + super.toString()
                + " Primer fill: " + primerFill
                + " Diabetis gestacional: " + diabetisGestacional;
    }
}