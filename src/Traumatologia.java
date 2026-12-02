public class Traumatologia extends Pacient {

    private String zonaLesio;

    /**
     * Constructor de traumatologia.
     * @param codi codi del pacient
     * @param nom nom del pacient
     * @param edat edat del pacient
     * @param alergia alergies a medicaments
     * @param zonaLesio zona del cos lesionada
     */
    public Traumatologia(int codi, String nom, int edat,
                         boolean alergia, String zonaLesio) {

        super(codi, nom, edat, alergia);
        this.zonaLesio = zonaLesio;
    }

    /** @return copia del pacient */
    @Override
    public Pacient copia() {
        Traumatologia p = new Traumatologia(getCodi(), getNom(),
                getEdat(), getAlergia(), zonaLesio);

        p.setGrauUrgencia(getGrauUrgencia());

        return p;
    }

    /** @return dades del pacient */
    @Override
    public String toString() {
        return "Traumatologia: " + super.toString()
                + " Zona lesio: " + zonaLesio;
    }
}