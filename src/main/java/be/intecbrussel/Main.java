package be.intecbrussel;

import be.intecbrussel.model.Country;
import be.intecbrussel.model.President;
import be.intecbrussel.service.CountryService;
import be.intecbrussel.service.PresidentService;


public class Main {
    public static void main(String[] args) {
        CountryService countryService = new CountryService();
        PresidentService presidentService = new PresidentService();

        // CREATE: Voeg landen en presidenten toe
        President francePresident = new President("Emmanuel Macron", 47);
        Country france = new Country("France", 67000000);
        france.setPresident(francePresident);

        President belgiumPresident = new President("Alexander De Croo", 49);
        Country belgium = new Country("Belgium", 11500000);
        belgium.setPresident(belgiumPresident);

        President italyPresident = new President("Sergio Mattarella", 83);
        Country italy = new Country("Italy", 59000000);
        italy.setPresident(italyPresident);

        President spainPresident = new President("Pedro Sánchez", 53);
        Country spain = new Country("Spain", 47000000);
        spain.setPresident(spainPresident);

        President netherlandsPresident = new President("Mark Rutte", 57);
        Country netherlands = new Country("Netherlands", 17500000);
        netherlands.setPresident(netherlandsPresident);

        President germanyPresident = new President("Frank-Walter Steinmeier", 69);
        Country germany = new Country("Germany", 83000000);
        germany.setPresident(germanyPresident);

        // Opslaan in database
        countryService.createCountry(france);
        countryService.createCountry(belgium);
        countryService.createCountry(italy);
        countryService.createCountry(spain);
        countryService.createCountry(netherlands);
        countryService.createCountry(germany);

        System.out.println("CREATE: 6 landen en presidenten toegevoegd");

        // READ: Haal een land op
        countryService.readCountry("Belgium").ifPresent(country ->
                System.out.println("READ: Gevonden land -> " + country));

        // READ: Haal een president op
        presidentService.readPresident("Emmanuel Macron").ifPresent(president ->
                System.out.println("READ: Gevonden president -> " + president));

        // UPDATE: Pas populatie van Belgium aan
        Country updatedBelgium = new Country("Belgium", 12000000);
        countryService.updateCountry(updatedBelgium);
        System.out.println("UPDATE: Belgium populatie aangepast");

        // Controleer update
        countryService.readCountry("Belgium").ifPresent(country ->
                System.out.println("UPDATED DATA: " + country));

        // UPDATE: Pas leeftijd van Macron aan
        President updatedMacron = new President("Emmanuel Macron", 50);
        presidentService.updatePresident(updatedMacron);
        System.out.println("UPDATE: Macron leeftijd aangepast");

        // Controleer update
        presidentService.readPresident("Emmanuel Macron").ifPresent(president ->
                System.out.println("UPDATED DATA: " + president));

        // DELETE: Verwijder Spain
        countryService.deleteCountry("Spain");
        System.out.println("DELETE: Spain verwijderd");

        // Controleer delete
        countryService.readCountry("Spain").ifPresentOrElse(
                c -> System.out.println("Spain bestaat nog: " + c),
                () -> System.out.println("Spain is niet meer in de database!")
        );


        // DELETE: Verwijder Pedro Sánchez
        presidentService.deletePresident("Pedro Sánchez");
        System.out.println("DELETE: Pedro Sánchez verwijderd!");

        // Controleer delete
        presidentService.readPresident("Pedro Sánchez").ifPresentOrElse(
                p -> System.out.println("Pedro Sánchez bestaat nog: " + p),
                () -> System.out.println("Pedro Sánchez is niet meer in de database!")
        );
    }
}