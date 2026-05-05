package models;

import java.time.LocalDate;

public class Destillering {
    private String newMakeNr;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double maengdeVaeske;
    private double alkoholprocent;
    private String maltbatch;
    private String kornsort;
    private String destilleri;

    public Destillering(String newMakeNr, LocalDate startDato, LocalDate slutDato, double maengdeVaeske, double alkoholprocent, String maltbatch, String kornsort, String destilleri) {
        this.newMakeNr = newMakeNr;
        this.startDato = startDato;
        this.slutDato = slutDato;
        this.maengdeVaeske = maengdeVaeske;
        this.alkoholprocent = alkoholprocent;
        this.maltbatch = maltbatch;
        this.kornsort = kornsort;
        this.destilleri = destilleri;
    }

    public boolean gyldigDato(){
        if (startDato.isBefore(slutDato)){
            return true;
        }
        return false;
    }

    public boolean gyldigMængde(){
        if (maengdeVaeske > 0){
            return true;
        }
        else return false;
    }

    public boolean gyldigAlkoholprocent(){
        if (alkoholprocent >= 0 && alkoholprocent <= 100){
            return true;
        }
        return false;
    }

    public String getNewMakeNr() {
        return newMakeNr;
    }

    public LocalDate getStartDato() {
        return startDato;
    }

    public LocalDate getSlutDato() {
        return slutDato;
    }

    public double getVaeske() {
        return maengdeVaeske;
    }

    public double getAlkoholprocent() {
        return alkoholprocent;
    }

    public String getMaltbatch() {
        return maltbatch;
    }

    public String getKornsort() {
        return kornsort;
    }

    public String getDestilleri() {
        return destilleri;
    }
}
