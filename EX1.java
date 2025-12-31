class EX1 {
    private int heure, minute, seconde;
    
    EX1(int heure) {
        this.heure = heure;
    }
    
   EX1(int heure, int minute) {
        this(heure);
        this.minute = minute;
    }
    
    EX1(int heure, int minute, int seconde) {
        this(heure, minute);
        this.seconde = seconde;
    }
    
    void affiche() {
        System.out.println("Il est : " + heure + " heures " + minute + " minutes " + seconde + " secondes");
    }
    
    public static void main(String[] args) {
       EX1 t = new EX1(10);
        t.affiche();
        t = new EX1(10, 12);
        t.affiche();
        t = new EX1(10, 12, 45);
        t.affiche();
    }
}