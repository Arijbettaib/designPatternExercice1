package org.example;

class FabriqueVehiculeElectricité implements FabriqueVehicule {

    @Override
    public Automobile creeAutomobile(String couleur, int puissance, String modele, int espace) {
        return new AutomobileElectricité(couleur, puissance, modele, espace);
    }

    @Override
    public Scooter creeScooter(String modele, String couleur, int puissance) {
        return new ScooterElectricité(modele, couleur, puissance);
    }
}

