package models;

public class Fad {
    private int stoerrelse;
    private String tidligereIndhold;
    private String leverandoer;
    private String ID;
    private double aktuelMaengdeVaeske;

    public Fad(double akteulMaengdeVaeske, String ID, String leverandoer, String tidligereIndhold, int stoerrelse) {
        this.aktuelMaengdeVaeske = akteulMaengdeVaeske;
        this.ID = ID;
        this.leverandoer = leverandoer;
        this.tidligereIndhold = tidligereIndhold;
        this.stoerrelse = stoerrelse;
    }


    public boolean gyldigStoerrelse(){
        if (stoerrelse > 0){
            return true;
        }
        return false;
    }

    public boolean isFuld(){
        if (stoerrelse == aktuelMaengdeVaeske){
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

    public double getAktuelMaengdeVaeske() {
        return aktuelMaengdeVaeske;
    }

}
