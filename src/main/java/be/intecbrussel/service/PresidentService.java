package be.intecbrussel.service;

import be.intecbrussel.connection.EntityManagerProvider;
import be.intecbrussel.model.Country;
import be.intecbrussel.model.President;
import be.intecbrussel.repository.PresidentRepository;
import jakarta.persistence.EntityManager;

import java.util.Optional;

public class PresidentService {
    private PresidentRepository presidentRepository =  new PresidentRepository();

    public void createPresident(President president) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        presidentRepository.createPresident(em, president);
        em.close();
    }

    public Optional<President> readPresident(String name) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        Optional<President> optionalPresident = presidentRepository.readPresident(em, name);
        em.close();
        return optionalPresident;
    }

    public void updatePresident(President president) {
        EntityManager em = EntityManagerProvider.getEntityManager();

        String presidentName = president.getName();
        Optional<President> dbOptionalPresident = presidentRepository.readPresident(em, presidentName);
        if (dbOptionalPresident.isEmpty()) {
            em.close();
            return;
        }
        President dbPresident = dbOptionalPresident.get();
        dbPresident.updateWith(president);
        presidentRepository.updatePresident(em, president);
        em.close();
    }

    public void updatePresidentButEasier(President president) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        presidentRepository.updatePresident(em, president);
        em.close();
    }

    public void deletePresident(String name) {
        EntityManager em = EntityManagerProvider.getEntityManager();
        Optional<President> president = presidentRepository.readPresident(em, name);

        if (president.isPresent()){
            presidentRepository.deletePresident(em, president.get());
        }

        em.close();
    }
}
