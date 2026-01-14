package pkg10.classlar;

import com.enesbayram.Ogrenci;

public class Test {
    public static void main(String[] args) {
        //bir sınıf var.biz bir sınıfın içindeki değişkenlere erişebilmek için 
        //o clastan neste türetmemiz gerekiyor.new
        Ogrenci ogrenci1=new Ogrenci(7,"ali","çağdaş");//ogrenci1 adında Ogrenci sınıfında nesne türetti
        // new den sonraki bölüm ogrenci sınıfın constructerıdır nesneyi türetmeden önce constructer çalışır
        //öğrencideki constructera parametre gönderdi
        //Constructor(yapıcı metod)
        //idtediğin constructerı burda belirterek kullanabilirsin
        
        //ogrenci1.id=5;
        //ogrenci1.isim="enes";
        //ogrenci1.soyisim="bayram";
        //ogrenci1.cinsiyet --> diyip ulaşamazsın
        
        
        /*
        ERİŞİM BELİRLEYİCİLERİ(Access Modifiers)
        public    :her yerden erişilebilir kısıtlama yok.
        private   :sadece bulunduğu class içinden erişilebilir
        
        -------
        protected :bulunduğu class içinden ve o classı miras alan alt classlardan erişilebilir
        */
        
        System.out.println("Ogrencinin bilgileri");
        System.out.println("İD:"+ogrenci1.id);
        System.out.println("İsim:"+ogrenci1.isim);
        System.out.println("Soyisim:"+ogrenci1.soyisim);
        ogrenci1.cinsiyetYadir();
    }
    
}
