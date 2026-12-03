package metier;

import model.Resultat;

public class Calculatrice implements ICalculatrice {

    @Override
    public Resultat somme(double a, double b) {
        return new Resultat(a, b, "+", a + b);
    }

    @Override
    public Resultat soustraction(double a, double b) {
        return new Resultat(a, b, "-", a - b);
    }

    @Override
    public Resultat multiplication(double a, double b) {
        return new Resultat(a, b, "*", a * b);
    }

    @Override
    public Resultat division(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division par zéro impossible");
        }
        return new Resultat(a, b, "/", a / b);
    }
}