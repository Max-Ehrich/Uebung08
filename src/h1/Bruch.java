package h1;

public class Bruch {
    int zaehler;
    int nenner;

    public Bruch(int zaehler, int nenner) {
        this.zaehler = zaehler;
        this.nenner = nenner;
    }
    private int ggt(int x,int y){
        while(y!=0){
            int rest =x%y;
            x=y;
            y=rest;

        }
        return x;

    }
    public void shorten(){
       int g=ggt(zaehler,nenner);
       zaehler= zaehler/g;
       nenner=nenner/g;

    }
    public boolean hasSameValueAs(Bruch b){
        return this.zaehler*nenner ==this.nenner*zaehler;
    }
}
