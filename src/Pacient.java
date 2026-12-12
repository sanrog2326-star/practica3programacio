import java.io.Serializable;

public abstract class Pacient implements Serializable {

    private int codi;
    private String nom;
    private int edat;
    private boolean alergia;
    private double grauUrgencia;

    /**
     * Constructor del pacient.
     * @param codi codi identificador
     * @param nom nom del pacient
     * @param edat edat del pacient
     * @param alergia alergies a medicaments
     */
    public Pacient(int codi, String nom, int edat, boolean alergia) {
        this.codi = codi;
        this.nom = nom;
        this.edat = edat;
        this.alergia = alergia;
        grauUrgencia = -1;
    }

    /** @return codi del pacient */
    public int getCodi() {
        return codi;
    }

    /** @return nom del pacient */
    public String getNom() {
        return nom;
    }

    /** @return edat del pacient */
    public int getEdat() {
        return edat;
    }

    /** @return si te alergies */
    public boolean getAlergia() {
        return alergia;
    }

    /** @return grau d'urgencia */
    public double getGrauUrgencia() {
        return grauUrgencia;
    }

    /**
     * Modifica el grau d'urgencia.
     * @param grauUrgencia nou grau
     */
    protected void setGrauUrgencia(double grauUrgencia) {
        this.grauUrgencia = grauUrgencia;
    }

    /** @return grau d'urgencia calculat */
    public double calcularGrauUrgencia() {
        return edat / 20.0;
    }

    /**
     * Assigna el grau d'urgencia al pacient.
     */
    public void assignarGrauUrgencia() {
        grauUrgencia = calcularGrauUrgencia();

        if (grauUrgencia > 5)
            grauUrgencia = 5;
    }

    /** @return copia del pacient */
    public abstract Pacient copia();

    /** @return dades del pacient */
    @Override
    public String toString() {
        return "Codi: " + codi + " Nom: " + nom
                + " Edat: " + edat + " Alergia: " + alergia
                + " Grau urgencia: " + grauUrgencia;
    }
}