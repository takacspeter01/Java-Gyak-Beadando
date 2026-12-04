package org.example.java_gyak_spring_beadando.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "processzor")
public class Processzor {
    @Id
    private Long id;

    private String gyarto;
    private String tipus;

    public Processzor() {
    }

    public Processzor(Long id, String gyarto, String tipus) {
        this.id = id;
        this.gyarto = gyarto;
        this.tipus = tipus;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGyarto() {
        return gyarto;
    }

    public void setGyarto(String gyarto) {
        this.gyarto = gyarto;
    }

    public String getTipus() {
        return tipus;
    }

    public void setTipus(String tipus) {
        this.tipus = tipus;
    }
}
