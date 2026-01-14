package Yigit;
class eleman{
    int icerik;

    public eleman(int icerik) {
        this.icerik = icerik;
    }
     
}
class yigit{
    eleman[]dizi;
    int ust;
    int N;

    public yigit(int N) {
        this.N = N;
        dizi=new eleman[N];
        ust=-1;
    }
    boolean bosMu(){
      return ust==-1;  
    }
    boolean doluMu(){
        return ust==N-1;
    }
    void push(eleman e){
        if (!doluMu()) {
            ust++;
            dizi[ust]=e;
        }
    }
    eleman pop(){
        if (!bosMu()) {
            ust--;
            return dizi[ust+1];
        }
        return null;
    }
    eleman top(){
        if (bosMu()) {
            return dizi[ust];
            
        }
        else return null;
    }
}
public class Diziyle_Yigit_1 {
    
    public static void main(String[] args) {
        yigit y =new yigit(15);
        for (int i = 0; i < 10; i++) {
            y.push(new eleman(i));
        }
        while (!y.bosMu()) {            
            System.out.println(y.pop().icerik);
        }
    }
    
}
