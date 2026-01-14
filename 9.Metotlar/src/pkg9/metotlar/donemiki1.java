package pkg9.metotlar;

public class donemiki1 {
    
    public static boolean palinromMu(String kelime){
        if (kelime==null || kelime.isEmpty()) {
            return false;
        }
        
        int i=0;
        int j=kelime.length()-1;
        
        while (i<j) {            
            if (kelime.charAt(i)!=kelime.charAt(j)) 
                return false;
             i++;
        j--;   
            
        }
        
        
        return true;
        
    }
    
    
    
    public static void main(String[] args) {
        
        String kelime="level";
        boolean durum=palinromMu(kelime);
        if (durum) 
            System.out.println("polindrom");   
        
        else
            System.out.println("degil");
    }
    
}
