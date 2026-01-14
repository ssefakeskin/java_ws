package pkg8.diziler;
import java.lang.reflect.Array;
import java.util.Arrays;

public class patikaders2 {
    
    public static void main(String[] args) {
        int[] list={1,2,3,4,5,6,7};
        int[] list2={5,67,78,2,13,1};
        Arrays.fill(list, 10);//list in tüm elamanlarına 10 atar
        System.out.println(Arrays.toString(list));//dizideki elemanları direk ekrana bastırmak için
        Arrays.sort(list);//dizideki elamanları küçükten büyüğe sıralar
        System.out.println(Arrays.binarySearch(list,3));//dizideki 3 ü arar indisini yazdırır
        int[] copyList=Arrays.copyOf(list, 4);//list dizisini 4 boyutlu kopyalar 
        int[] copyList2=Arrays.copyOfRange(list, 2, 5);//2 dahil 5 dahil değil verilen indisler arasındakini kopyalar
        System.out.println(Arrays.equals(list, list2));//iki dizinin eşitliğini kontrol etmek için kullanılır
        
    }
    
}
