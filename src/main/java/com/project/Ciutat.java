package com.project;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "Ciutats")
public class Ciutat implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ciutatId;

    @Column(nullable = false)
    private String nom;

    @Column(nullable = false)
    private String pais;

    @Column(nullable = false)
    private int poblacio;

    @OneToMany(mappedBy = "ciutat", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Ciutada> ciutadans = new HashSet<>();

    public Ciutat() {}

    public Ciutat(String nom, String pais, int poblacio) {
        this.nom = nom;
        this.pais = pais;
        this.poblacio = poblacio;
    }
    public Ciutat(String nom) {
        this.nom = nom;
    }
    
    @Override
    public String toString() {
        StringBuilder noms = new StringBuilder();
        for (Ciutada c : ciutadans) {
            if (noms.length() > 0) noms.append(", ");
            noms.append(c.getNom()).append(" ").append(c.getCognom());
        }
        return ciutatId + ": " + nom + " (" + pais + "), poblacio=" + poblacio
                + ", ciutadans=[" + noms + "]";
    }

    public Long getCiutatId() {
        return ciutatId;
    }
    public void setCiutatId(Long ciutatId) {
        this.ciutatId = ciutatId;
    }
    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPais() {
        return pais;
    }
    public void setPais(String pais) {
        this.pais = pais;
    }
    public int getPoblacio() {
        return poblacio;
    }
    public void setPoblacio(int poblacio) {
        this.poblacio = poblacio;
    }
    public Set<Ciutada> getCiutadans() {
        return ciutadans;
    }
    public void setCiutadans(Set<Ciutada> newciutadans) {
                Set<Ciutada> desired = (newciutadans == null) ? new HashSet<>() : new HashSet<>(newciutadans);
        for (Ciutada current : new HashSet<>(this.ciutadans)) {
            if (!desired.contains(current)) {
                removeCiutada(current);
            }
        }
        for (Ciutada ciutada : desired) {
            if (!this.ciutadans.contains(ciutada)) {
                addCiutada(ciutada);
            }
        }
    }
        public void addCiutada(Ciutada ciutada) {
        ciutadans.add(ciutada);
        ciutada.setCiutat(this);
    }

    public void removeCiutada(Ciutada ciutada) {
        ciutadans.remove(ciutada);
        ciutada.setCiutat(null);
    }
}