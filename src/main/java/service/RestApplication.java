package service;

import org.glassfish.jersey.server.ResourceConfig;

/** Configuration JAX-RS : Jersey cherche les ressources dans le package "service". */
public class RestApplication extends ResourceConfig {
    public RestApplication() {
        packages("service");
    }
}
