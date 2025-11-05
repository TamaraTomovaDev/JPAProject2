package be.intecbrussel.repository;

import be.intecbrussel.model.President;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class PresidentRepository {
    public void createPresident(EntityManager em, President president) {
        em.getTransaction().begin();
        em.persist(president);
        em.getTransaction().commit();
    }

    public Optional<President> readPresident(EntityManager em, String name) {
        President president = em.find(President.class, name);
        return Optional.ofNullable(president);
    }

    public void updatePresident(EntityManager em, President president) {
        em.getTransaction().begin();
        em.merge(president);
        em.getTransaction().commit();
    }

    public void deletePresident(EntityManager em, President president) {
        em.getTransaction().begin();
        em.remove(president);
        em.getTransaction().commit();
    }
}
