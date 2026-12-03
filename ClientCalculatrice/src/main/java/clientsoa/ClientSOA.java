package clientsoa;

import clientsoa.generated.CalculatriceWS;
import clientsoa.generated.ICalculatrice;

public class ClientSOA {
    public static void main(String[] args) {
        CalculatriceWS service = new CalculatriceWS();
        ICalculatrice port = service.getCalculatricePort();

        double a = 34;
        double b = 39;

        System.out.println("Somme          : " + a + " + " + b + " = " + port.somme(a, b));
        System.out.println("Soustraction   : " + a + " - " + b + " = " + port.soustraction(a, b));
        System.out.println("Multiplication : " + a + " * " + b + " = " + port.multiplication(a, b));
        System.out.println("Division       : " + a + " / " + b + " = " + port.division(a, b));

        // Division par zéro : le service renvoie un SOAP Fault
        try {
            System.out.println(port.division(10, 0));
        } catch (Exception e) {
            System.out.println("Erreur reçue : " + e.getMessage());
        }
    }
}