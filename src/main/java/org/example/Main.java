package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("Catalogue Électricité:");
        FabriqueVehicule fabriqueElec = new FabriqueVehiculeElectricité();
        Catalogue catalogueElec = new Catalogue(fabriqueElec);
        catalogueElec.afficherCatalogue();

        System.out.println("\nCatalogue Essence:");
        FabriqueVehicule fabriqueEssence = new FabriqueVehiculeEssence();
        Catalogue catalogueEssence = new Catalogue(fabriqueEssence);
        catalogueEssence.afficherCatalogue();
    }
}
