package servicews;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import model.Resultat;

@WebService(name = "ICalculWS")
public interface ICalculWS {

    @WebMethod(operationName = "somme")
    Resultat somme(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "soustraction")
    Resultat soustraction(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "multiplication")
    Resultat multiplication(@WebParam(name = "a") double a, @WebParam(name = "b") double b);

    @WebMethod(operationName = "division")
    Resultat division(@WebParam(name = "a") double a, @WebParam(name = "b") double b);
}