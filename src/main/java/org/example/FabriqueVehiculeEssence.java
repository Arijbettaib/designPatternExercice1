package org.example;

class FabriqueVehiculeEssence implements FabriqueVehicule {

    @Override
    public Automobile creeAutomobile(String couleur, int puissance, String modele, int espace) {
        return new AutomobileEssence(couleur, puissance, modele, espace);
    }

    @Override
    public Scooter creeScooter(String modele, String couleur, int puissance) {
        return new ScooterEssence(modele, couleur, puissance);
    }
}