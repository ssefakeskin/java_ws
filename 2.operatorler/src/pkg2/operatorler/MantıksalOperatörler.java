package pkg2.operatorler;

public class MantıksalOperatörler {

    public static void main(String[] args) {
        /*
        
       && --> ve : koşullarının hepsinin true olması lazım
       || --> veya : bir tane true varsa true dur
       ! -->değil : sonuçun zıttını almak için kullanılır
       ?: --> üçlü operatör(ternary operatör) : 
        
         */
//     boolean a=!true;
//     System.out.println(a);
//     boolean sonuc=!(a>b);
//     boolean sonuc= a>2 && b<7;
//     boolean sonuc= a>2 || b<1;
//     boolean sonuc = a>4 ? true : false;
//     a 4 ten büyük mü büyükse true ata değilse(:) false ata

        int a = 5;
        int b = 3;
        
        String sonuc = a>7 ? "EVET BUYUKTUR" : "HAYIR KUCUKTUR"   ;  
       

        System.out.println("Sonuc: " +sonuc);

    }

}
