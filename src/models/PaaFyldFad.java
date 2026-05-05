package models;

import java.time.LocalDate;

public class PaaFyldFad {
    private LocalDate dato;
    private double maengde;
    private String type;
    private Fad fad;
    private Destillering destillering;

    public PaaFyldFad(LocalDate dato, double maengde, String type, Fad fad, Destillering destillering) {
        this.dato = dato;
        this.maengde = maengde;
        this.type = type;
        this.fad = fad;
        this.destillering = destillering;
    }

    public LocalDate getDato() {
        return dato;
    }

    public double getMaengde() {
        return maengde;
    }

    public String getType() {
        return type;
    }

    public Fad getFad() {
        return fad;
    }

    public Destillering getDestillering() {
        return destillering;
    }


}
