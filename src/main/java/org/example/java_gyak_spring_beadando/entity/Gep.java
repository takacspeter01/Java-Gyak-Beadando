package org.example.java_gyak_spring_beadando.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "gep")
public class Gep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String gyarto;
    private String tipus;
    private Double kijelzo;
    private Integer memoria;
    private Integer merevlemez;
    private String videovezerlo;
    private Integer ar;

    @ManyToOne
    @JoinColumn(name = "processzorid")
    private Processzor processzor;

    @ManyToOne
    @JoinColumn(name = "oprendszerid")
    private Oprendszer oprendszer;

    private Integer db;

    public Gep() {
    }

    public Gep(Long id, String gyarto, String tipus, Double kijelzo, Integer memoria, Integer merevlemez, String videovezerlo, Integer ar, Processzor processzor, Oprendszer oprendszer, Integer db) {
        this.id = id;
        this.gyarto = gyarto;
        this.tipus = tipus;
        this.kijelzo = kijelzo;
        this.memoria = memoria;
        this.merevlemez = merevlemez;
        this.videovezerlo = videovezerlo;
        this.ar = ar;
        this.processzor = processzor;
        this.oprendszer = oprendszer;
        this.db = db;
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

    public Double getKijelzo() {
        return kijelzo;
    }

    public void setKijelzo(Double kijelzo) {
        this.kijelzo = kijelzo;
    }

    public Integer getMemoria() {
        return memoria;
    }

    public void setMemoria(Integer memoria) {
        this.memoria = memoria;
    }

    public Integer getMerevlemez() {
        return merevlemez;
    }

    public void setMerevlemez(Integer merevlemez) {
        this.merevlemez = merevlemez;
    }

    public String getVideovezerlo() {
        return videovezerlo;
    }

    public void setVideovezerlo(String videovezerlo) {
        this.videovezerlo = videovezerlo;
    }

    public Integer getAr() {
        return ar;
    }

    public void setAr(Integer ar) {
        this.ar = ar;
    }

    public Processzor getProcesszor() {
        return processzor;
    }

    public void setProcesszor(Processzor processzor) {
        this.processzor = processzor;
    }

    public Oprendszer getOprendszer() {
        return oprendszer;
    }

    public void setOprendszer(Oprendszer oprendszer) {
        this.oprendszer = oprendszer;
    }

    public Integer getDb() {
        return db;
    }

    public void setDb(Integer db) {
        this.db = db;
    }
}
