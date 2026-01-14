package AhmetCinar1;

public class Classlar {
    //Bir class içinde birden fazla metod kullanımı
    //dikkat edilececek nokta parametre tipleri ve geriye dönen değer
    public Classlar(){//Constructer
        topla(4,5);
        System.out.println(topla());
    }
    public Classlar(int x,int y){
        topla(x,y);
    }
    
    public  void topla(int a,int b){
        System.out.println(a+b);
    }
    public  int topla(){
        System.out.println(6+7);
        return(6+7);
    }
    
    
    public static void main(String[] args) {
        Classlar x=new Classlar();//constructerlı kullanım
        Classlar x1=new Classlar(5,12);
    //x.topla(3,6);
       // System.out.println(x.topla());//constructersz kullanım
    }
 
            
    
}
