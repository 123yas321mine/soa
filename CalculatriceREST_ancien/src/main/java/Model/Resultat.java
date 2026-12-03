package Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.io.Serializable;

/** Entité JPA : une ligne de la table "resultats". */
@Entity
@Table(name = "resultats")
public class Resultat implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double operande1;
    private double operande2;
    private String operation;
    private double valeur;

    public Resultat() { }

    public Resultat(double operande1, double operande2, String operation, double valeur) {
        this.operande1 = operande1;
        this.operande2 = operande2;
        this.operation = operation;
        this.valeur = valeur;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getOperande1() { return operande1; }
    public void setOperande1(double operande1) { this.operande1 = operande1; }
    public double getOperande2() { return operande2; }
    public void setOperande2(double operande2) { this.operande2 = operande2; }
    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public double getValeur() { return valeur; }
    public void setValeur(double valeur) { this.valeur = valeur; }
}
