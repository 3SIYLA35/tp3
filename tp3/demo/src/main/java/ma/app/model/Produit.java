package ma.app.model;

import java.math.BigDecimal;

public class Produit {
    private Long id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private int stock;
    public Produit(){}
    public Produit(Long id,String nom,String description,BigDecimal prix ,int stock){
        this.id=id;this.nom=nom;this.description=description;this.prix=prix;this.stock=stock;
    }

    public String getDescription() {
        return description;
    }

    public Long getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public BigDecimal getPrix() {
        return prix;
    }

    public int getStock() {
        return stock;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrix(BigDecimal prix) {
        this.prix = prix;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
    
}
