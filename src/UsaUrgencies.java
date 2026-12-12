public class UsaUrgencies {
    static LlistaPacients llista = new LlistaPacients();
    // Creem els pacients
    static Pacient p1 = new Ginecologia(1, "Anna", 30,
                false, false, true);

    static Pacient p2 = new Traumatologia(2, "Marc", 66,
                true, "Brac");

    static Pacient p3 = new Cardiologia(3, "Joan", 50,
                false, 22);

    static Pacient p4 = new Altres(4, "Maria", 25,
                false, "Mal de cap");
    public static void main(String[] args) {
    
        
        validacioAfegirPacient(llista);
        validacioAssignarGrauUrgencia(llista);
        validacioIncrementarGrauUrgencia(llista);
        validacioTreurePacientMesUrgent(llista);
    }

    private static void validacioAfegirPacient(LlistaPacients llista){
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("\n\nValidar afegir pacient\n");

        // Afegim els pacients a la llista
        try {
            llista.afegir(p1);
            llista.afegir(p2);
            llista.afegir(p3);
            llista.afegir(p4);

        } catch (SalaPlena exc) {
            System.out.println(exc.toString());
        }
         // Mostrem la llista
        System.out.println(llista);

    }

    private static void validacioAssignarGrauUrgencia(LlistaPacients llista){
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("\n\nValidar assignarGrauUrgencia\n");
        p3.assignarGrauUrgencia();
        p1.assignarGrauUrgencia();
        p4.assignarGrauUrgencia();
        p2.assignarGrauUrgencia();
        System.out.println("Grau d'urgència del pacient 3: " + p3.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 1: " + p1.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 4: " + p4.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 2: " + p2.getGrauUrgencia());

    }

    private static void validacioIncrementarGrauUrgencia(LlistaPacients llista){
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("\n\nValidar incrementarGrauUrgencia\n");
        llista.incrementarGrauUrgencia(1.5);
        System.out.println("Grau d'urgència del pacient 3: " + p3.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 1: " + p1.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 4: " + p4.getGrauUrgencia());
        System.out.println("Grau d'urgència del pacient 2: " + p2.getGrauUrgencia());
    }

    private static void validacioTreurePacientMesUrgent(LlistaPacients llista){
        System.out.println("----------------------------------------------------------------------------------------------");
        System.out.println("\n\nValidar treurePacientMesUrgent\n");
        Pacient pacientUrgent = llista.treurePacientMesUrgent();
        if (pacientUrgent != null) {
            System.out.println("S'ha tret el pacient amb grau d'urgència més alt: " + pacientUrgent);
        } else {
            System.out.println("La llista està buida, no s'ha pogut treure cap pacient.");
        }
    }
}