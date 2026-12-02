public class UsaUrgencies {

    public static void main(String[] args) {

        LlistaPacients llista = new LlistaPacients();

        // Creem els pacients
        Pacient p1 = new Ginecologia(1, "Anna", 30,
                false, false, true);

        Pacient p2 = new Traumatologia(2, "Marc", 66,
                true, "Brac");

        Pacient p3 = new Cardiologia(3, "Joan", 50,
                false, 22);

        Pacient p4 = new Altres(4, "Maria", 25,
                false, "Mal de cap");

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
}