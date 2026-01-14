package pkg12.polimorfizm;


 class SINIF{
       /* public SINIF(){
            System.out.println("sınıf oluşturucusu çalışıyor");
        }
        */
        public void goster(){
            System.out.println("Sınıf classındaki goster metodu çalışır");
        }
        
    }

public class Polimorfizm_1 {
   
    
    

    public static void main(String[] args) {
       //Kalıtım ile iç içedir 
        /*
            er--
                |--> asker    asker a =new asker();
       yüzbası--              asker a=new er();  *askerdir ama er türünden türetilmiştir
                              asker a=new yüzbası();  *sol tarafta kalıtım veren sağ tarafta kalıtım alan
       
       *nesneye ait hangi yordamın çağırılacağı  bilinemiyorsa buna geç bağlama denir
       
       */
        SINIF B1=new SINIF();
        SINIF[] a1=new SINIF[3];//class dizisi tanımlama
        SINIF[][] c=new SINIF[3][2];//3 satır 2 sütun class dizisi
        a1[0].goster();
        a1[1].goster();
        a1[2].goster();
        B1.goster();
        
        
    }
    
}
