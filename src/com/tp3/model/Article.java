package com.tp3.model;

/**
 * Classe représentant un Article du catalogue (Couche Modèle)
 */
public class Article {
    private int id;
    private String description;
    private String marque;
    private double prix;
    private int stock;

    // Constructeur complet (utilisé pour la lecture des données existantes)
    public Article(int id, String description, String marque, double prix, int stock) {
        this.id = id;
        this.description = description;
        this.marque = marque;
        this.prix = prix;
        this.stock = stock;
    }

    // Constructeur sans ID (utilisé pour l'ajout d'un nouvel article avant insertion en BD)
    public Article(String description, String marque, double prix, int stock) {
        this(0, description, marque, prix, stock);
    }

    // --- GETTERS (Pour accéder aux données) ---
    
    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getMarque() {
        return marque;
    }

    public double getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    // --- SETTERS (Pour modifier les données) ---

    public void setId(int id) {
        this.id = id;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setPrix(double prix) {
        this.prix = prix;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
}