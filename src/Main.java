class Vehicule {
    String marque;
    int vitesseMax;

    public Vehicule(String marque, int vitesseMax) {
        this.marque = marque;
        this.vitesseMax = vitesseMax;
    }

    void decrire() {
        System.out.println("vitesseMax :" + vitesseMax + " marque :" + marque);
    }
}

 class Voiture extends Vehicule{
        int nmbPort;
        public Voiture(String marque, int vitesseMax,int nmbPort){
           super(marque, vitesseMax);
            this.nmbPort = nmbPort;
        }
        @Override
     void decrire(){
            super.decrire();
            System.out.println("Nombre de portes : " + nmbPort + "\n");
        }

 }

 class Bicycle extends Vehicule {
    String type;
    public Bicycle(String marque, int vitesseMax,String type ) {
        super(marque, vitesseMax);
        this.type = type;
    }
     @Override
     void decrire() {
         System.out.println("vitesseMax: " + vitesseMax + ", marque: " + marque +", type: "+ type );
     }
 }

public class Main {
    public static void main(String[] args) {
        Vehicule myVehicule = new Vehicule("BMW", 200);
        myVehicule.decrire();

        Voiture myVoiture = new Voiture("Audi", 300, 2);
        myVoiture.decrire();

        Vehicule myBicycle = new Bicycle("velo", 50, "standard");
        myBicycle.decrire();
    }
}

