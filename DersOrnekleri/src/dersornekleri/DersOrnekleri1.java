package dersornekleri;

import java.util.Scanner;

public class DersOrnekleri1 {

    public static void main(String[] args) {

        //if e en yakın döngü whiledır
        
        
        
        /* double f =41;
      double c =(f-32)*5/9;
        System.out.println(c);
         */
 /* int yas=27;
        if (yas>17) {
            System.out.println("Yetiskin");
            
        }
        else if(yas>5){
        System.out.println("Cocuk");}
        else{
System.out.println("Bebek");}
         */
 /*  Scanner k=new Scanner(System.in);
     
        System.out.print("Bir Sayi Giriniz: ");
        int sayi= k.nextInt();
        if (sayi%2==0) {
            System.out.println("Sayi Cifttir");
        }
        else{
            System.out.println("Sayi Tektir");
        }
         */
  Scanner k= new Scanner(System.in);
  System.out.println("vize notunuz giriniz: ");
        int vize=k.nextInt();
        System.out.println("final notunuz giriniz ");
        int finalnot=k.nextInt();
        double yss = (vize*0.4) +(finalnot*0.6);
        if (yss>=50 && finalnot>=50) {
            System.out.print("Gecti");
        }
        else {
            System.out.println("but notunuzu giriniz");
       int but=k.nextInt();
       yss=vize*0.4+but*0.6;
       
       if(yss>=50 && but>=50)
                System.out.println("Gectiniz");
       else
                System.out.println("SENEYE TEKRAR BEKLERIZ");
       
       
       
        }
            
                    
            
        
        }
         
 /* Scanner k =new Scanner(System.in);
       
    
      int toplam=0;
        System.out.print("Sayi Giriniz: ");
  int n =k.nextInt();
  for (int i=0;i<=n;i++){
     toplam+=i; 
  }
  
  
            System.out.println(toplam);
         */
 
 
/* Scanner k=new Scanner(System.in);
        System.out.println("bir a sayisi giriniz: ");
        int a =k.nextInt();
        System.out.println("bir b sayisi giriniz: ");
        int b =k.nextInt();
        if (a==b) {
            System.out.println(a);
          */  
        }
        

// a-->4
// b-->12;8;4
