package AhmetCinar;




public class NewClass {
    
    public static int yaz(int a){
        
        if (a>=1) {
            System.out.println(a);
        --a;
            return yaz(a);
        }
        else if  (a<=1) {
            System.out.println(a);
            ++a;
                return yaz(a);
            }




return yaz(a);
    }
    public static void main(String[] args) {
        yaz(3);
    }
    
}
