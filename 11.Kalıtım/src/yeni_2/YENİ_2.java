package yeni_2;

class hayvan{
    public void yemekyer(){
        System.out.println("hayvan yemek yer");
    }
}
class kedi extends hayvan{
    public void mirlar(){
        System.out.println("kedi mırlar");
    }
}
class VAN_KEDISI extends kedi{
    public void goster(){
        System.out.println("Van kedisi farklı gözlere sahiptir");
    }
}
public class YENİ_2 {
    public static void main(String[] args) {
    hayvan ASLAN=new hayvan();
ASLAN.yemekyer();
kedi minnos=new kedi();minnos.mirlar();minnos.yemekyer();
VAN_KEDISI x=new VAN_KEDISI();
x.yemekyer();

final kedi vv=new kedi();//classlarda
vv.yemekyer();
//vv den başka bir şey türetlimez
    }
            
    
}
