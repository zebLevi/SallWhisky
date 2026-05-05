package models;

import java.time.LocalDate;

public class Destillering {
    private String newMakeID;
    private LocalDate startDato;
    private LocalDate slutDato;
    private double maengdeVaeske;
    private double alkoholprocent;
    private String maltbatch;
    private String kornsort;
    private String destilleri;
    private String rygMatr;

    public Destillering(String newMakeID, LocalDate startDato, LocalDate slutDato, double maengdeVaeske, double alkoholprocent, String maltbatch, String kornsort, String destilleri) {
        this.newMakeID = newMakeID;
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

    public void setMaengdeVaeske(double maengdeVaeske) {
        this.maengdeVaeske = maengdeVaeske;
    }

    public String getNewMakeNr() {
        return newMakeID;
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
