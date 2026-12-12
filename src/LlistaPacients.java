import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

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
    public void incrementarGrauUrgencia(double x) {

        if (x <= 0) {
            throw new IllegalArgumentException(
                "El valor a incrementar ha de ser positiu"
            );
        }

        for (int i = 0; i < nElem; i++) {

            double aux = llista[i].getGrauUrgencia() + x;

            llista[i].setGrauUrgencia(aux);
        }
    }

    /**
     * @return pacient amb grau d'urgència més alt de la llista.
     * En cas d'empat, retorna el primer que troba.
     * Eliminem de la llista el pacient amb grau d'urgència més alt i el guardem en un fitxer extern.
     */
    public Pacient treurePacientMesUrgent(){
            Pacient pacientUrgent = llista[0];
            int posicio = -1;
            
            if (nElem <= 0){
                return null;
            } else {
                // Busquem el pacient amb grau d'urgència més alt i guardem la seva posició
                for (int i=1; i<nElem; i++){
                    if (llista[i].getGrauUrgencia() > pacientUrgent.getGrauUrgencia()){
                        pacientUrgent = llista[i];
                        posicio = i;
                    }
                }
                // Si hem trobat el pacient, el treiem de la llista
                if (posicio != -1) {
                    for (int b = posicio; b < nElem - 1; b++) {
                        llista[b] = llista[b + 1];
                    }
                    nElem--;
                }
                //Guardem el pacient amb grau d'urgència més alt en un fitxer extern
                try (BufferedWriter escriptor = 
                    new BufferedWriter(new FileWriter("pacientsAtesos.txt", true))) {
                    
                    escriptor.write("------------------------");
                    escriptor.newLine();
                    escriptor.write(pacientUrgent.toString());
                    escriptor.newLine();
                    escriptor.write("------------------------");
                    escriptor.newLine();

                } catch (IOException e) {

                    System.out.println("Error en guardar el pacient al fitxer.");
                }
                return pacientUrgent;
            }
    }

    /**
     * Guarda tots els pacients de la llista en un fitxer serialitzat.
     * @param nomFitxer nom del fitxer on es guardaran els pacients
     * @throws IOException si hi ha algun error en escriure el fitxer
     */
    public void guardarPacients(String nomFitxer) throws IOException {

        try (ObjectOutputStream sortida =
                new ObjectOutputStream(new FileOutputStream(nomFitxer))) {

            sortida.writeInt(nElem);

            for (int i = 0; i < nElem; i++) {
                sortida.writeObject(llista[i]);
            }
        }
    }
    
    /**
    * Carrega els pacients d'un fitxer serialitzat.
    * Substitueix el contingut actual de la llista.
    * @param nomFitxer nom del fitxer d'on es carregaran els pacients
    * @throws IOException si hi ha algun error en llegir el fitxer
    * @throws ClassNotFoundException si no es troba la classe d'un objecte
    */
    public void carregarPacients(String nomFitxer)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(nomFitxer))) {

            int quantitat = entrada.readInt();

            if (quantitat < 0 || quantitat > MAX_PACIENTS) {
                throw new IOException("Nombre de pacients no vàlid.");
            }

            Pacient[] novaLlista = new Pacient[MAX_PACIENTS];

            for (int i = 0; i < quantitat; i++) {
                Object objecte = entrada.readObject();

                if (!(objecte instanceof Pacient)) {
                    throw new IOException("El fitxer conté un objecte que no és un pacient.");
                }

                novaLlista[i] = (Pacient) objecte;
            }

            llista = novaLlista;
            nElem = quantitat;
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