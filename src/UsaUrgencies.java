import java.util.Scanner;
import java.io.IOException;

public class UsaUrgencies {

    private static Scanner teclat = new Scanner(System.in);

    public static void main(String[] args) {

        LlistaPacients llista = new LlistaPacients();

        int opcio;

        do {
            System.out.println("\n==================================");
            System.out.println(" GESTIÓ DE LA SALA D'URGÈNCIES");
            System.out.println("==================================");
            System.out.println("1. Afegir pacient");
            System.out.println("2. Assignar grau d'urgència");
            System.out.println("3. Incrementar grau d'urgència");
            System.out.println("4. Treure pacient més urgent");
            System.out.println("5. Guardar pacients (serialització)");
            System.out.println("6. Carregar pacients (serialització)");
            System.out.println("7. Carregar pacients des de fitxer de text");
            System.out.println("8. Mostrar tots els pacients");
            System.out.println("9. Fer consultes");
            System.out.println("0. Sortir");
            System.out.print("Escull una opció: ");

            opcio = llegirEnter();

            switch (opcio) {

                case 1:
                    afegirPacient(llista);
                    break;

                case 2:
                    assignarUrgencia(llista);
                    break;

                case 3:
                    incrementarUrgencia(llista);
                    break;

                case 4:
                    treureMesUrgent(llista);
                    break;

                case 5:
                    guardarPacients(llista);
                    break;

                case 6:
                    carregarPacients(llista);
                    break;

                case 7:
                    carregarText(llista);
                    break;

                case 8:
                    System.out.println(llista);
                    break;

                case 9:
                    menuConsultes(llista);
                    break;

                case 0:
                    System.out.println("Sortint del programa...");
                    break;

                default:
                    System.out.println("Opció incorrecta.");
            }

        } while (opcio != 0);

        teclat.close();
    }

    /**
     * Llegeix un enter per teclat.
     * @return valor enter introduït
     */
    private static int llegirEnter() {

        while (!teclat.hasNextInt()) {
            System.out.println("Has d'introduir un nombre enter.");
            teclat.nextLine();
        }

        int valor = teclat.nextInt();
        teclat.nextLine();

        return valor;
    }

    /**
     * Llegeix un real per teclat.
     * @return valor real introduït
     */
    private static double llegirDouble() {

        while (!teclat.hasNextDouble()) {
            System.out.println("Has d'introduir un nombre.");
            teclat.nextLine();
        }

        double valor = teclat.nextDouble();
        teclat.nextLine();

        return valor;
    }

    /**
     * Demana les dades i afegeix un pacient a la llista.
     */
    private static void afegirPacient(LlistaPacients llista) {

        System.out.println("\nTipus de pacient:");
        System.out.println("1. Ginecologia");
        System.out.println("2. Traumatologia");
        System.out.println("3. Cardiologia");
        System.out.println("4. Altres");

        int tipus = llegirEnter();

        System.out.print("Codi: ");
        int codi = llegirEnter();

        System.out.print("Nom: ");
        String nom = teclat.nextLine();

        System.out.print("Edat: ");
        int edat = llegirEnter();

        System.out.print("Té al·lèrgia? (true/false): ");
        boolean alergia = Boolean.parseBoolean(teclat.nextLine());

        Pacient pacient = null;

        switch (tipus) {

            case 1:
                System.out.print("És el primer fill? (true/false): ");
                boolean primerFill =
                        Boolean.parseBoolean(teclat.nextLine());

                System.out.print("Té diabetis gestacional? (true/false): ");
                boolean diabetis =
                        Boolean.parseBoolean(teclat.nextLine());

                pacient = new Ginecologia(
                        codi, nom, edat, alergia,
                        primerFill, diabetis);
                break;

            case 2:
                System.out.print("Zona de la lesió: ");
                String zona = teclat.nextLine();

                pacient = new Traumatologia(
                        codi, nom, edat, alergia, zona);
                break;

            case 3:
                System.out.print("Minuts des de l'inici dels símptomes: ");
                int minuts = llegirEnter();

                pacient = new Cardiologia(
                        codi, nom, edat, alergia, minuts);
                break;

            case 4:
                System.out.print("Explicació del pacient: ");
                String explicacio = teclat.nextLine();

                pacient = new Altres(
                        codi, nom, edat, alergia, explicacio);
                break;

            default:
                System.out.println("Tipus de pacient incorrecte.");
                return;
        }

        try {
            llista.afegir(pacient);
            System.out.println("Pacient afegit correctament.");
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Assigna el grau d'urgència a un pacient.
     */
    private static void assignarUrgencia(LlistaPacients llista) {

        System.out.print("Codi del pacient: ");
        int codi = llegirEnter();

        double grau = llista.assignarGrauUrgencia(codi);

        if (grau == -1) {
            System.out.println("No s'ha trobat el pacient.");
        } else {
            System.out.println("Grau d'urgència assignat: " + grau);
        }
    }

    /**
     * Incrementa el grau d'urgència de tots els pacients.
     */
    private static void incrementarUrgencia(LlistaPacients llista) {

        System.out.print("Quants punts vols incrementar? ");
        double x = llegirDouble();

        try {
            llista.incrementarGrauUrgencia(x);
            System.out.println("Graus d'urgència incrementats.");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Treu el pacient més urgent.
     */
    private static void treureMesUrgent(LlistaPacients llista) {

        Pacient pacient = llista.treurePacientMesUrgent();

        if (pacient == null) {
            System.out.println("La sala està buida.");
        } else {
            System.out.println("Pacient atès:");
            System.out.println(pacient);
            System.out.println("Les dades s'han guardat a pacientsAtesos.txt.");
        }
    }

    /**
     * Guarda tots els pacients en un fitxer serialitzat.
     */
    private static void guardarPacients(LlistaPacients llista) {

        try {
            llista.guardarPacients("pacients.dat");
            System.out.println("Pacients guardats correctament.");
        } catch (IOException e) {
            System.out.println("Error en guardar els pacients.");
        }
    }

    /**
     * Carrega tots els pacients d'un fitxer serialitzat.
     */
    private static void carregarPacients(LlistaPacients llista) {

        try {
            llista.carregarPacients("pacients.dat");
            System.out.println("Pacients carregats correctament.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error en carregar els pacients: "
                    + e.getMessage());
        }
    }

    /**
     * Carrega pacients des d'un fitxer de text.
     */
    private static void carregarText(LlistaPacients llista) {

        System.out.print("Nom del fitxer: ");
        String nomFitxer = teclat.nextLine();

        try {
            llista.carregarPacientsText(nomFitxer);
            System.out.println("Pacients carregats correctament.");
        } catch (IOException e) {
            System.out.println("Error en llegir el fitxer: "
                    + e.getMessage());
        } catch (SalaPlena e) {
            System.out.println(e.getMessage());
        }
    }

   
    private static void menuConsultes(LlistaPacients llista) {

        int opcio;

        do {
            System.out.println("\n========== CONSULTES ==========");
            System.out.println("1. Comptar pacients d'una especialitat");
            System.out.println("2. Grau d'urgència màxim d'una especialitat");
            System.out.println("3. Comptar pacients amb al·lèrgies");
            System.out.println("4. Comptar dones amb diabetis gestacional");
            System.out.println("5. Comptar pacients de cardiologia amb més de X minuts");
            System.out.println("0. Tornar al menú principal");
            System.out.print("Escull una opció: ");

            opcio = llegirEnter();

            switch (opcio) {

                case 1:
                    System.out.print("Especialitat: ");
                    String especialitat = teclat.nextLine();

                    System.out.println("Nombre de pacients: "
                            + llista.comptarEspecialitat(especialitat));
                    break;

                case 2:
                    System.out.print("Especialitat: ");
                    especialitat = teclat.nextLine();

                    double maxim = llista.grauMaximEspecialitat(especialitat);

                    if (maxim == -1) {
                        System.out.println("No hi ha pacients d'aquesta especialitat.");
                    } else {
                        System.out.println("Grau màxim: " + maxim);
                    }
                    break;

                case 3:
                    System.out.println("Pacients amb al·lèrgies: "
                            + llista.comptarPacientsAlergies());
                    break;
                /*
                case 4:
                    System.out.println("Dones amb diabetis gestacional: "
                            + llista.comptarDiabetisGestacional());
                    break;

                case 5:
                    System.out.print("Introdueix els minuts: ");
                    int minuts = llegirEnter();

                    System.out.println("Pacients de cardiologia: "
                            + llista.comptarCardiologiaMesMinuts(minuts));
                    break;
                */
                case 0:
                    System.out.println("Tornant al menú principal...");
                    break;

                default:
                    System.out.println("Opció incorrecta.");
            }

        } while (opcio != 0);
    }
}