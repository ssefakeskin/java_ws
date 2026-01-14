package isci;

public class isci_public {
    public String isci_adi=new String();
    public int isci_kodu;
    private int maas;
    private void zam_yap(){
            System.out.println(this.isci_adi+"'nın zamlı maası= "+this.maas*0.05+this.maas);
}
    public static void main(String[] args) {
        isci_dernegi uye_1=new isci_dernegi();
        uye_1.ID=45;
        uye_1.dernek_kodu=22;
        uye_1.dernege_giris();//aynı paketten olduğu için protectedlara erişilebilir
        isci_public uye_2=new isci_public();
        uye_2.isci_adi="Mehmet";
        uye_2.isci_kodu=21;
        uye_2.maas=2400;
        uye_2.zam_yap();
        
        aadres_bilgileri isci_adres=new aadres_bilgileri();
        isci_adres.cadde="aaaa";
        isci_adres.mahalle="ddd";
        isci_adres.adres_yaz();
    }
            
    
}
