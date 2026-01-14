package pkg9.metotlar;

public class soresta1 {
    public static void main(String[] args) {
        //kendisine parametre olarak gelen n tamsayısı kadar adınızı ekrana yazan method yazınız.
        print(5, "Sefa");
    }
    public static void print(int miktar,String isimsoyisim){
        for (int i = 0; i < miktar; i++) {
            System.out.println(isimsoyisim);
        }
    }
}
