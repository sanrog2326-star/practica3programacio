import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.BufferedReader;
import java.io.FileReader;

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
    public void guardarPacients(String nomFitxer) {

        try {
            ObjectOutputStream sortida =
                new ObjectOutputStream(new FileOutputStream(nomFitxer));

            sortida.writeInt(nElem);

            for (int i = 0; i < nElem; i++) {
                sortida.writeObject(llista[i]);
            }

            sortida.close();

            System.out.println("Pacients guardats correctament.");

        } catch (IOException e) {
            System.out.println("Error en guardar els pacients.");
        }
    }
     
    /**
    * Carrega els pacients d'un fitxer serialitzat.
    * Substitueix el contingut actual de la llista.
    * @param nomFitxer nom del fitxer d'on es carregaran els pacients
    * @throws IOException si hi ha algun error en llegir el fitxer
    * @throws ClassNotFoundException si no es troba la classe d'un objecte
    */
   public void carregarPacients(String nomFitxer) {

        try {
            ObjectInputStream entrada =
                new ObjectInputStream(new FileInputStream(nomFitxer));

            int quantitat = entrada.readInt();

            if (quantitat < 0 || quantitat > MAX_PACIENTS) {
                System.out.println("Nombre de pacients no vàlid.");
                entrada.close();
                return;
            }

            Pacient[] novaLlista = new Pacient[MAX_PACIENTS];

            for (int i = 0; i < quantitat; i++) {
                novaLlista[i] = (Pacient) entrada.readObject();
            }

            llista = novaLlista;
            nElem = quantitat;

            entrada.close();

            System.out.println("Pacients carregats correctament.");

        } catch (IOException e) {
            System.out.println("Error en llegir el fitxer.");

        } catch (ClassNotFoundException e) {
            System.out.println("No s'ha trobat la classe del pacient.");
        }
    }


    /**
     * Carrega pacients des d'un fitxer de text.
     * Cada línia conté les dades d'un pacient separades per punt i coma.
     * @param nomFitxer nom del fitxer
     * @throws IOException si hi ha errors de lectura o de format
     * @throws SalaPlena si la sala s'omple
     */

    public void carregarPacientsText(String nomFitxer) {

        try {
            BufferedReader lector =
                new BufferedReader(new FileReader(nomFitxer));

            String linia;

            while ((linia = lector.readLine()) != null) {

                String[] dades = linia.split(";");

                Pacient p = null;

                switch (dades[0]) {

                    case "G":
                        p = new Ginecologia(
                            Integer.parseInt(dades[1]),
                            dades[2],
                            Integer.parseInt(dades[3]),
                            Boolean.parseBoolean(dades[4]),
                            Boolean.parseBoolean(dades[5]),
                            Boolean.parseBoolean(dades[6])
                        );
                        break;

                    case "T":
                        p = new Traumatologia(
                            Integer.parseInt(dades[1]),
                            dades[2],
                            Integer.parseInt(dades[3]),
                            Boolean.parseBoolean(dades[4]),
                            dades[5]
                        );
                        break;

                    case "C":
                        p = new Cardiologia(
                            Integer.parseInt(dades[1]),
                            dades[2],
                            Integer.parseInt(dades[3]),
                            Boolean.parseBoolean(dades[4]),
                            Integer.parseInt(dades[5])
                        );
                        break;

                    case "A":
                        p = new Altres(
                            Integer.parseInt(dades[1]),
                            dades[2],
                            Integer.parseInt(dades[3]),
                            Boolean.parseBoolean(dades[4]),
                            dades[5]
                        );
                        break;
                }

                if (p != null) {
                    afegir(p);
                }
            }

            lector.close();

            System.out.println("Pacients carregats correctament.");

        } catch (IOException e) {
            System.out.println("Error en llegir el fitxer.");

        } catch (SalaPlena e) {
            System.out.println("La sala està plena.");

        } catch (NumberFormatException e) {
            System.out.println("Error en el format de les dades.");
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

   //MENÚ de CONSULTES 
    /**
     * Consulta 1: Compta els pacients d'una especialitat.
     * @param especialitat especialitat que volem consultar
     * @return nombre de pacients
     */

    public int comptarEspecialitat(String especialitat) {

        int comptador = 0;

        for (int i = 0; i < nElem; i++) {

            if (especialitat.equalsIgnoreCase("Ginecologia")
                    && llista[i] instanceof Ginecologia) {
                comptador++;
            }

            if (especialitat.equalsIgnoreCase("Traumatologia")
                    && llista[i] instanceof Traumatologia) {
                comptador++;
            }

            if (especialitat.equalsIgnoreCase("Cardiologia")
                    && llista[i] instanceof Cardiologia) {
                comptador++;
            }

            if (especialitat.equalsIgnoreCase("Altres")
                    && llista[i] instanceof Altres) {
                comptador++;
            }
        }

        return comptador;
    }
    
    /**
     * Consulta 2: Busca el grau d'urgència més alt d'una especialitat.
     * @param especialitat especialitat que volem consultar
     * @return grau més alt o -1 si no hi ha pacients
     */
    public double grauMaximEspecialitat(String especialitat) {

        double maxim = -1;

        for (int i = 0; i < nElem; i++) {

            boolean coincideix = false;

            if (especialitat.equalsIgnoreCase("Ginecologia")
                    && llista[i] instanceof Ginecologia) {
                coincideix = true;
            }

            if (especialitat.equalsIgnoreCase("Traumatologia")
                    && llista[i] instanceof Traumatologia) {
                coincideix = true;
            }

            if (especialitat.equalsIgnoreCase("Cardiologia")
                    && llista[i] instanceof Cardiologia) {
                coincideix = true;
            }

            if (especialitat.equalsIgnoreCase("Altres")
                    && llista[i] instanceof Altres) {
                coincideix = true;
            }

            if (coincideix
                    && llista[i].getGrauUrgencia() > maxim) {
                maxim = llista[i].getGrauUrgencia();
            }
        }

        return maxim;
    }

    /**
     * Consulta 3: Comptem el nombre de pacients amb al·lergies
     * @return nombre de pacients amb al·lergies
     */

    public int comptarPacientsAlergies() {

        int comptador = 0;

        for (int i = 0; i < nElem; i++) {

            if (llista[i].getAlergia()) {
                comptador++;
            }
        }

        return comptador;
    }

    /**
     * Consulta 4: Comptar dones que tenen diabetis gestional
     * @return nombre de dones amb diabetis gestional
     */
    public int comptarDiabetisGestacional() {

        int comptador = 0;

        for (int i = 0; i < nElem; i++) {

            if (llista[i] instanceof Ginecologia) {

                Ginecologia p = (Ginecologia) llista[i];

                if (p.getDiabetisGestacional()) {
                    comptador++;
                }
            }
        }

        return comptador;
    }
    /**
     * Consulta 5:Comptar pacients de cardiologia amb  més de X minuts de símptomes
     * @param x nombre de minuts
     * @return nombre de pacients amb més de X minuts de símptomes
     */
    public int comptarCardiologiaMesMinuts(int minuts) {

        int comptador = 0;

        for (int i = 0; i < nElem; i++) {

            if (llista[i] instanceof Cardiologia) {

                Cardiologia p = (Cardiologia) llista[i];

                if (p.getMinutsSimptomes() > minuts) {
                    comptador++;
                }
            }
        }

        return comptador;
    }
}