package metier;

import model.Resultat;

public interface ICalculatrice {
    Resultat somme(double a, double b);
    Resultat soustraction(double a, double b);
    Resultat multiplication(double a, double b);
    Resultat division(double a, double b);
}