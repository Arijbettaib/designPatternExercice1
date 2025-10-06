package org.example;

class AutomobileElectricité extends Automobile {

    public AutomobileElectricité(String couleur, int puissance, String modele, int espace) {
        super(couleur, puissance, modele, espace);
    }

    @Override
    public void affichageCaracteristiques() {
        System.out.println("Automobile Électricité:");
        System.out.println("Modèle: " + modele);
        System.out.println("Couleur: " + couleur);
        System.out.println("Puissance: " + puissance + "cv" );
        System.out.println("Espace: " + espace  + "places" );
    }
}