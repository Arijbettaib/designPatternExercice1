package org.example;

class Catalogue {
    private FabriqueVehicule fabrique;

    public Catalogue(FabriqueVehicule fabrique) {
        this.fabrique = fabrique;
    }

    public void afficherCatalogue() {
        Automobile auto = fabrique.creeAutomobile("Rouge", 150, "Modèle X", 5);
        Scooter scooter = fabrique.creeScooter("ScootY", "Noir", 50);

        auto.affichageCaracteristiques();
        System.out.println();
        scooter.affichageCaracteristiques();
    }
}

