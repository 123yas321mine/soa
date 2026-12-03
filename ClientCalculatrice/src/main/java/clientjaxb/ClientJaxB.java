package clientjaxb;

import clientjaxb.generated.CalculWSService;
import clientjaxb.generated.ICalculWS;
import clientjaxb.generated.Resultat;

public class ClientJaxB {
    public static void main(String[] args) {
        ICalculWS port = new CalculWSService().getCalculWSPort();

        double a = 34, b = 39;

        afficher(port.somme(a, b));
        afficher(port.soustraction(a, b));
        afficher(port.multiplication(a, b));
        afficher(port.division(a, b));

        try {
            afficher(port.division(10, 0));
        } catch (Exception e) {
            System.out.println("Erreur reçue : " + e.getMessage());
        }
    }

    private static void afficher(Resultat r) {
        System.out.println("Opération : " + r.getOperande1() + " " + r.getOperation()
                + " " + r.getOperande2() + " = " + r.getValeur());
    }
}