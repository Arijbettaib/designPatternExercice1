package org.example;

class ScooterEssence extends Scooter {

    public ScooterEssence(String modele, String couleur, int puissance) {
        super(modele, couleur, puissance);
    }

    @Override
    public void affichageCaracteristiques() {
        System.out.println("Scooter Essence:");
        System.out.println("Modèle: " + modele);
        System.out.println("Couleur: " + couleur);
        System.out.println("Puissance: " + puissance + " CV");
    }
}
