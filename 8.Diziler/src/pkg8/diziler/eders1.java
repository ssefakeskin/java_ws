package pkg8.diziler;
public class eders1 {
    public static void main(String[] args) {
       double[] myList={1.3,2.4,3.5,4.9,5.6,6.7}; 
       double total=0;
       double max= myList[0];
       for(double number:myList){
           if (max<number) {
               max=number;
           }
           total+=number;
           System.out.println(number);
           
           
       }
        System.out.println("Toplam: "+total);
        System.out.println("En Buyuk: "+max);
        
    }
    
}
