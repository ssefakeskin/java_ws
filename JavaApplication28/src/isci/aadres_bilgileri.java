package isci;

class aadres_bilgileri {
    String mahalle;
    String cadde;
    void adres_yaz(){
        System.out.println(this.mahalle+" mahallesi "+this.cadde+" caddesi");        
    }
    public static void main(String[] args) {
        aadres_bilgileri adres=new aadres_bilgileri();
        adres.cadde="gazi";
        adres.mahalle="kultur";
        adres.adres_yaz();
    }
            
    
}
