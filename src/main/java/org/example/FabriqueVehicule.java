package org.example;

interface FabriqueVehicule {
    Automobile creeAutomobile(String couleur, int puissance, String modele, int espace);
    Scooter creeScooter(String modele, String couleur, int puissance);
}