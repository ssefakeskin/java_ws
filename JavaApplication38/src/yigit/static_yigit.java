package yigit;

public class static_yigit {
    int kapasite;
    int[]yigit;
    int gosterge;
    public  static_yigit(int boyut){
        this.kapasite=boyut;
        yigit=new int[boyut];
        gosterge=-1;
    }
    void push(int item){
        if (!is_full()) {
            gosterge++;//-1 --> 0
            yigit[gosterge]=item;
            System.out.println("Eklenen Eleman:"+item);
        }
        else{
            System.out.println("yigit doludur");
        }
    }
    int pop(){
        if (!is_empty()) {
           gosterge--;//gosterge=3 --> 2
            return yigit[gosterge+1];
        }
        else
            System.out.println("Yigit bostur");
        
            return -1;
        
        
        }
    int peek(){
        
        System.out.println("En üstteki eleman"+yigit[gosterge]);
        return yigit[gosterge];}
    boolean is_empty (){//gosterge - 1 ise
        if (gosterge==-1) {
            return true;
            
        }
        else return false;
        }
    boolean is_full (){
        if (gosterge==kapasite-1) return true ;
         
        else return false;
        
        
        }
    

    public static void main(String[] args) {
        int kapasite=10;
        static_yigit yigit=new static_yigit(10);
        System.out.println("Dizi dolu mu?"+yigit.is_full());
        System.out.println("Dizi boş mu ?"+yigit.is_empty());
        yigit.push(6);
        yigit.push(2);
        yigit.push(7);
        yigit.push(10);
        System.out.println("Silinen Eleman:"+yigit.pop());
        System.out.println("Silinen Eleman:"+yigit.pop());
        
        yigit.peek();
         System.out.println("Dizi boş mu ?"+yigit.is_empty());
        
        
    }
    
}
