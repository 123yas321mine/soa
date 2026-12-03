package servicews;

import jakarta.jws.WebService;
import model.Resultat;

@WebService(endpointInterface = "servicews.ICalculWS")
public class CalculWS implements ICalculWS {

    private metier.Calculatrice calculatrice = new metier.Calculatrice();

    @Override
    public Resultat somme(double a, double b) { return calculatrice.somme(a, b); }

    @Override
    public Resultat soustraction(double a, double b) { return calculatrice.soustraction(a, b); }

    @Override
    public Resultat multiplication(double a, double b) { return calculatrice.multiplication(a, b); }

    @Override
    public Resultat division(double a, double b) { return calculatrice.division(a, b); }
}