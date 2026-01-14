package pkg11.kalıtım;

public class Kalıtım {

    public static void main(String[] args) {
        //KALITIM
       class Kedi{
        //...   
       } 
        class Kaplan extends Kedi{
        //... KAPLAN KEDİNİN ÖZELLİKLERİNİ TAŞIR   
        }
        
        //Object superclass tır
       /* public class YeniBirSınıf extends Object {
            
        }*/
       /*
    ---------            OBJECT CLASSININ METODLARI      ---------
       
clone() : Bu nesnenin aynısını klonlar.

equals(Object obj) : obj nesnesi, bu nesneye eşit mi kontrolü yapar.

finalize() : İlgili nesne bellekten silinmeden hemen önce çağrılan yordam.

getClass() : Bu nesnenin çalışma anında sınıf bilgilerini geri döner.

hashCode() : Bu nesnenin hash kodunu geri döner.

notify() : Bu nesnenin bekleme havuzunda olan tek iş parçacığını (thread) uyandırır. (İlerleyen bölümlerde inceleyeceğiz)

notifyAll() : Bu nesnenin bekleme havuzundaki tüm iş parçacıklarını uyandırır. (İlerleyen bölümlerde inceleyeceğiz)

toString() : Bu nesnenin String tipinden ifadesini geri döner.

wait() : O andaki iş parçacığının (thread) beklemesini sağlar; bu bekleme notify() veya notifyAll() yordamları sayesinde sona erer.

wait(long timeout) : O andaki iş parçacığının belirtilen süre kadar beklemesini sağlar; bu bekleme notify() veya notifyAll() yordamları sayesinde sona erebilir.

wait(long timeout, int nanos) : O andaki iş parçacığının belirtilen gerçek süre kadar beklemesini sağlar; bu bekleme notify() veya notifyAll() yordamları sayesinde sona erebilir.

UcanYarasa-->Yarasa-->Hayvan-->Object

*sağa gittikçe soyutluk derecesi sola gittikçe somutluk derecesi artar
*somut denince new kelimesi aklına gelicek

super:Kalıtım aldığı classı gösterir o classın constructerını gösterir üst classa müdahale edilir
this:o anki classı gösterir

Object: Java tarafından otomatik ve gizli yerleştirilen sınıf

KOMPOZİSYON VE KALITIMDAN HANGİSİ KULLANILICAĞINA NASIL KARAR VERİLİR

-->Eğer bir classtan yeni bir class türetilecekse kompozisyon
-->Classı türetmek isteiyorum ama o classın özelliklerini kullanmak istiyorsan
tekrar tekrar nesne türetmek istemiyosan

**SINIFLAR ARASI İLİŞKİ OLMALIDIR

*eğer bir classta final kullanılmışsa o class türetilemez

*eğer kalıtımlar arasında aynı isimde metodlar varsa override olmaması için istediğim metodu kullanabilmek için
final kelimesi kullanılır

1.final classlar türetilemez
2.final metodllar overriding edilemez
3.final değişkenler sabittir

*/
    }
    
}
