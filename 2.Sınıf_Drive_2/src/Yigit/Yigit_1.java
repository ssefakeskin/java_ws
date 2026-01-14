package Yigit;
//çıkın
//eleman ekleme ve çıkarma en üstten yapılır,
//push-> eleman ekler
//pop-->eleman çeker
//LIFO prensibi ile çalışır

public class Yigit_1 {
private int maxSize;
private char[] stackArray;
private int top;//en üst indis

public Yigit_1(int max){
    maxSize=max;
    stackArray=new char[maxSize];
    top=-1;//yığıtın boş olduğunu gösterdiği için -1
}
public void push(char j){
    stackArray[++top]=j;
}
public char pop(){
   return stackArray[top--]; 
}
public boolean isEmpty(){
    return top==-1;
}
    public static void main(String[] args) {
        Yigit_1 y =new Yigit_1(100);
        char[] str="Merhaba".toCharArray();//tek tek karakterleri dizi eleamnına atammsı için chararray metodu kullandı
        for (int i = 0; i < str.length; i++) {
            y.push(str[i]);
        }
        while (y.isEmpty()==false) {            
            System.out.println(y.pop());
        }
    }
    
}
