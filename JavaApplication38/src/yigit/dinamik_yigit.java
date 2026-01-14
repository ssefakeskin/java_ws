package yigit;
class eleman {
    int icerik;
    eleman ileri;
    eleman(int icerik){
        this.icerik=icerik;
        this.ileri=null;
    }
    
}




public class dinamik_yigit {
    eleman gosterge;
    public dinamik_yigit(){
        gosterge=null;
    }
    
    void push (eleman yeni){
        
     
            yeni.ileri=gosterge;
            gosterge =yeni;
            System.out.println("Eklenen eleman"+yeni.icerik);
            
        
}
    eleman pop(){
        eleman temp=gosterge;
        if (!is_empty()) {
            gosterge=gosterge.ileri;
        }
        System.out.println("Silinen Eleman:"+temp.icerik);
        return temp;
}
    eleman peek(){
    return gosterge;
    }
        boolean is_empty(){
           
            return gosterge==null;}
    
    
    public static void main(String[] args) {
      dinamik_yigit yigit= new dinamik_yigit();
      eleman e1= new eleman(5);
      eleman e2= new eleman(1);
      eleman e3= new eleman(7);
      eleman e4= new eleman(3);
        System.out.println(yigit.is_empty());
      yigit.push(e1);
      yigit.push(e2);
      yigit.push(e3);
      yigit.push(e4);
      yigit.pop();
       yigit.pop();
        System.out.println(yigit.is_empty());
        System.out.println("En üstteki eleman"+yigit.peek().icerik);
        
        
        
    }
    
}
