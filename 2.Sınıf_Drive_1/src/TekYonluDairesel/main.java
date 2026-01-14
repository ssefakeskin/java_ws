package TekYonluDairesel;

public class main {
    public static void main(String[] args) {
        TekYonluBagliDaireselListe t=new TekYonluBagliDaireselListe();
        t.ekle(52);
        t.ekle(65);
        t.ekle(79);
        t.ekle(21);
        t.ekle(152);
        t.ekle(165);
        t.ekle(179);
        t.ekle(121);
        
        t.sil(52);
        t.sil(121);
        t.sil(21);
        t.listele();
        
    }
    
}
