package serveur;

import jakarta.xml.ws.Endpoint;

public class ServeurJWS {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8082/calculatrice", new service.Calculatrice());
        Endpoint.publish("http://localhost:8082/calculws", new servicews.CalculWS());
        System.out.println("Ancien : http://localhost:8082/calculatrice?wsdl");
        System.out.println("Nouveau : http://localhost:8082/calculws?wsdl");
    }
}