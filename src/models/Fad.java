package models;

import java.util.ArrayList;

public class Fad {
    private double stoerrelse;
    private String tidligereIndhold;
    private String leverandoer;
    private String ID;
    private double aktuelmaengdeVaeske;

    public Fad(double aktuelmaengdeVaeske, String ID, String leverandoer, String tidligereIndhold, double stoerrelse) {
        this.aktuelmaengdeVaeske = aktuelmaengdeVaeske;
        this.ID = ID;
        this.leverandoer = leverandoer;
        this.tidligereIndhold = tidligereIndhold;
        this.stoerrelse = stoerrelse;
    }


    public ArrayList getHistorie() {
        return null;
    }

    public boolean gyldigStoerrelse() {
        if (stoerrelse > 0) {
            return true;
        }
        return false;
    }

    public boolean erFuld() {
        if (stoerrelse == aktuelmaengdeVaeske) {
            return true;
        }
        return false;
    }

    public double getStoerrelse() {
        return stoerrelse;
    }

    public String getTidligereIndhold() {
        return tidligereIndhold;
    }

    public String getLeverandoer() {
        return leverandoer;
    }

    public String getID() {
        return ID;
    }

    public double getAktuelmaengdeVaeske() {
        return aktuelmaengdeVaeske;
    }

}
