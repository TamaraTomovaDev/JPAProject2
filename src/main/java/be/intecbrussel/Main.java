package be.intecbrussel;

import be.intecbrussel.model.Country;
import be.intecbrussel.model.President;
import be.intecbrussel.service.CountryService;
import be.intecbrussel.service.PresidentService;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        CountryService countryService = new CountryService();
        PresidentService presidentService = new PresidentService();

        System.out.println("=== STEP 1: CREATE PRESIDENTS ===");
        President p1 = new President("John Smith", 55);
        President p2 = new President("Maria Lopez", 48);
        President p3 = new President("Akira Tanaka", 60);

        presidentService.createPresident(p1);
        presidentService.createPresident(p2);
        presidentService.createPresident(p3);

        System.out.println("\n=== STEP 2: CREATE COUNTRIES AND LINK PRESIDENTS ===");
        Country c1 = new Country("USA", 331_000_000);
        c1.setPresident(p1);

        Country c2 = new Country("Spain", 47_000_000);
        c2.setPresident(p2);

        Country c3 = new Country("Japan", 125_000_000);
        c3.setPresident(p3);

        countryService.createCountry(c1);
        countryService.createCountry(c2);
        countryService.createCountry(c3);

        System.out.println("\n=== STEP 3: READ DATA ===");
        countryService.readCountry("USA").ifPresent(System.out::println);
        presidentService.readPresident("John Smith").ifPresent(System.out::println);

        System.out.println("\n=== STEP 4: UPDATE PRESIDENT AND COUNTRY ===");
        p1.setAge(56);
        presidentService.updatePresident(p1);

        c1.setPopulation(340_000_000);
        countryService.updateCountry(c1);

        System.out.println("\n=== STEP 5: DELETE PRESIDENT AND COUNTRY ===");
        presidentService.deletePresident("Maria Lopez");
        countryService.deleteCountry("Spain");

        System.out.println("\n=== FINAL DATA ===");
        countryService.readCountry("USA").ifPresent(System.out::println);
        countryService.readCountry("Japan").ifPresent(System.out::println);
        presidentService.readPresident("John Smith").ifPresent(System.out::println);
        presidentService.readPresident("Akira Tanaka").ifPresent(System.out::println);
    }
}