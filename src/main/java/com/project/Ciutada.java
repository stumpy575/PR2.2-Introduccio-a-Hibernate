package com.project;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Ciutadans")
public class Ciutada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ciutadaId;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String cognom;

    @Column(nullable = false)
    private int edat;

    @ManyToOne(fetch = FetchType.LAZY)
    // nullable = true: el Main crea els ciutadans abans d'assignar-los a cap ciutat.
    @JoinColumn(name = "ciutat_id", nullable = true)
    private Ciutat ciutat;

    public Ciutada() {
    }

    public Ciutada(String nom, String cognom, int edat) {
        this.nom = nom;
        this.cognom = cognom;
        this.edat = edat;
    }
    public Ciutada(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return  ciutadaId + ": nom= " + nom + " " + cognom + ", edat=" + edat
                + ", ciutat=" + (ciutat != null ? ciutat.getNom() : "null") + "]";
    }

    public Long getCiutadaId() {
        return ciutadaId;
    }

    public void setCiutadaId(Long ciutadaId) {
        this.ciutadaId = ciutadaId;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getCognom() {
        return cognom;
    }

    public void setCognom(String cognom) {
        this.cognom = cognom;
    }

    public int getEdat() {
        return edat;
    }

    public void setEdat(int edat) {
        this.edat = edat;
    }

    public Ciutat getCiutat() {
        return ciutat;
    }

    public void setCiutat(Ciutat ciutat) {
        this.ciutat = ciutat;
    }


}
