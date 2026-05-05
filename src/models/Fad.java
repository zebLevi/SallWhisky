package models;

import java.util.ArrayList;

public class Fad {
    private int stoerrelse;
    private String tidligereIndhold;
    private String leverandoer;
    private String ID;
    private double maengdeVaeske;

    public Fad(double maengdeVaeske, String ID, String leverandoer, String tidligereIndhold, int stoerrelse) {
        this.maengdeVaeske = maengdeVaeske;
        this.ID = ID;
        this.leverandoer = leverandoer;
        this.tidligereIndhold = tidligereIndhold;
        this.stoerrelse = stoerrelse;
    }

    public String getType(){

    }

    public ArrayList getHistorie(){

    }

    public boolean gyldigStoerrelse(){
        if (stoerrelse > 0){
            return true;
        }
        return false;
    }

    public boolean erFuld(){
        if (stoerrelse == maengdeVaeske){
            return true;
        }
        return false;
    }

    public int getStoerrelse() {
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

    public double getMaengdeVaeske() {
        return maengdeVaeske;
    }
}
