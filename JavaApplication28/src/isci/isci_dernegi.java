package isci;

public class isci_dernegi {
    public int ID;
    protected int dernek_kodu;//protecred ile sadece aynı paket içerisinden erişim sağlanır.
    protected void dernege_giris(){
        System.out.println(this.ID+" ve "+this.dernek_kodu+ " ile dernege girisiniz yapıldı.");
        
    }
    public static void main(String[] args) {
        isci_dernegi i =new isci_dernegi();
        i.ID=123;
        i.dernek_kodu=11;
        i.dernege_giris();
        isci_public i_2=new isci_public();
        i_2.isci_adi="Ayse";
    }
    
}
