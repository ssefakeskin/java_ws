package pkg2_lab_patch_2;

public class Dugum {
    private int key,value;
    Dugum next;

    public Dugum(int key, int value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
 public int getKey(){
        return key;
    }
 public void setValue(int value){
     this.value=value;
 }
    public int getValue(){
        return value;
    }    
    public Dugum getNext(){
        return next;
    }
    public void setNext(Dugum next){
        this.next=next;
    }
    
}
