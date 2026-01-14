package pkg9.metotlar;

public class soresta8 {
    public static void main(String[] args) {
        //basket topu 3 mt yüksekliikten bırakılıyor her defasında önceki yüksekliğin %80 i kadar 
        //zıpladığına göre durana kadar dikey doğrultuda ne kadar yol aldığını gösteren metodu yazınız
        topunAldıgıYol();
        
    }
    public static void topunAldıgıYol(){
        double baslangic=300.0;
        double alınanYol=0.0;
        while (baslangic>=0.0) {            
            alınanYol=baslangic*0.8;
            baslangic-=baslangic*0.8;
        }
        System.out.println(alınanYol);
    }
}
