package be.intecbrussel.connection;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class EntityManagerProvider {

    // Maak één enkele instantie van EntityManagerFactory aan (singleton)
    // Deze factory wordt gebruikt om EntityManagers te creëren.
    // "countrydb" verwijst naar de persistence-unit die is gedefinieerd in persistence.xml
    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("countrydb");

    /**
     * Geeft een nieuwe EntityManager terug.
     * EntityManager is verantwoordelijk voor het uitvoeren van CRUD-operaties
     * en het beheren van de levenscyclus van entiteiten.
     *
     * @return een nieuwe EntityManager
     */
    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
