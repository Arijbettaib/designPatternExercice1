package org.example;

class AutomobileEssence extends Automobile {

    public AutomobileEssence(String couleur, int puissance, String modele, int espace) {
        super(couleur, puissance, modele, espace);
    }

    @Override
    public void affichageCaracteristiques() {
        System.out.println("Automobile Essence:");
        System.out.println("Modèle: " + modele);
        System.out.println("Couleur: " + couleur);
        System.out.println("Puissance: " + puissance );
        System.out.println("Espace: " + espace );
    }
}