package org.example;

class ScooterElectricité extends Scooter {

    public ScooterElectricité(String modele, String couleur, int puissance) {
        super(modele, couleur, puissance);
    }

    @Override
    public void affichageCaracteristiques() {
        System.out.println("Scooter Électricité:");
        System.out.println("Modèle: " + modele);
        System.out.println("Couleur: " + couleur);
        System.out.println("Puissance: " + puissance + " CV");
    }
}
