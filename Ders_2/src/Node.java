public class Node {
    private araba araba;
    private Node next;
    public Node(araba araba){
        this.araba=araba;
        this.next=null;
        
    }
    public araba getAraba(){
        return araba;
        
    }
    public void setAraba(araba araba){
        this.araba=araba;
    }
    public Node(araba araba){
        this.araba=araba;
        this.next=null;
        
    }
    public araba getNext(){
        return next;
        
    }
    public void setAraba(Node next){
        this.next=next;
    }
}
