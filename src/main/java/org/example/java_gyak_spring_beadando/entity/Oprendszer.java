package org.example.java_gyak_spring_beadando.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "oprendszer")
public class Oprendszer {
    @Id
    private Long id;

    @Column(nullable = false)
    private String nev;

    public Oprendszer() {
    }

    public Oprendszer(Long id, String nev) {
        this.id = id;
        this.nev = nev;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNev() {
        return nev;
    }

    public void setNev(String nev) {
        this.nev = nev;
    }
}
