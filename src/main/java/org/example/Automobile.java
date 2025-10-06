package org.example;

abstract class Automobile {
    protected String couleur;
    protected int puissance;
    protected String modele;
    protected int espace;

    public Automobile(String couleur, int puissance, String modele, int espace) {
        this.couleur = couleur;
        this.puissance = puissance;
        this.modele = modele;
        this.espace = espace;
    }

    public abstract void affichageCaracteristiques();
}
