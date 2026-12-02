public class Altres extends Pacient {

    private String explicacio;

    /**
     * Constructor d'altres especialitats.
     * @param codi codi del pacient
     * @param nom nom del pacient
     * @param edat edat del pacient
     * @param alergia alergies a medicaments
     * @param explicacio explicacio del pacient
     */
    public Altres(int codi, String nom, int edat,
                  boolean alergia, String explicacio) {

        super(codi, nom, edat, alergia);
        this.explicacio = explicacio;
    }

    /** @return copia del pacient */
    @Override
    public Pacient copia() {
        Altres p = new Altres(getCodi(), getNom(),
                getEdat(), getAlergia(), explicacio);

        p.setGrauUrgencia(getGrauUrgencia());

        return p;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return "Altres: " + super.toString()
                + " Explicacio: " + explicacio;
    }
}