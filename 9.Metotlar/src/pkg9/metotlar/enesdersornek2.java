package pkg9.metotlar;

import java.util.Scanner;

public class enesdersornek2 {
    static boolean  aktif=true;
       static int  hakSayisi=3;
    public static void main(String[] args) {
        //kullanıcıdan uygulamaya giriş yapmasını sağla.3hakkı olsun
        //3 hakkını doldurduğunda hesabını disable yap.doğru girerse sisteme giriş yapsın
       Scanner scanner=new Scanner(System.in);
        
        if (aktif) {
            if (hakSayisi>0) {                
                while (aktif) {                    
                    System.out.println("Kullanıcı adı:");
                    String username=scanner.nextLine();
                    System.out.println("Sifre:");
                    String password=scanner.nextLine();
                   boolean sonuc= login(username, password);
                    if (sonuc) {
                        System.out.println("Basarılı giris yapıldı:");
                        break;
                    }
                    else{
                        if (hakSayisi==0) {
                            aktif=false;//hesabı pasif yaptı
                            break;//döngüyü kırdı artık kullanıcı adı ve şifre sormasın
                        }
                    }
                    
                }
                if (aktif==false) {
                    System.out.println("Hak sayınız dolmustur");   
                }
            }
            else
                System.out.println("Hak sayınız doldu");
        }
        else
            System.out.println("Hesabınız aktif değil");
        
        
        
        
    }
    public static boolean login(String username,String password){
        //enes ----- 123
        if (username.equals("enes")&&password.equals("123")) {//equals ile eşitliğe bakılır
            return true;
        }
        else{
            hakSayisi--;
            System.out.println("Kullanıcı adı veya sifre yanlis");
            return false;
            
        }
    }
}
