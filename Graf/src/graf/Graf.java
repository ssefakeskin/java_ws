package graf;

public class Graf {
    
    private boolean adjMatrix[][];//komşuluk matrisi
    private int numVertices;//düğüm sayısı

    public Graf(int numVertices) {
        this.numVertices = numVertices;
        adjMatrix=new boolean[numVertices][numVertices];
    }
    public void addEdge(int i ,int j){//i j düğümleri arasına kenar eklemek için
        adjMatrix[i][j]=true;
        adjMatrix[j][i]=true;//yönsüz graf olduğu için
        
    }
     public void removeEdge(int i ,int j){//i j düğümleri arasına kenar eklemek için
        adjMatrix[i][j]=false;
        adjMatrix[j][i]=false;//yönsüz graf olduğu için
        
    }
     @Override
     public String toString(){
         String s="";
         for (int i = 0; i < numVertices; i++) {
             s=s+i+" ";
             for (boolean j:adjMatrix[i]) {
                 if (j) 
                     s=s+" 1";//kenar varsa 1
                 
                 else
                     s=s+" 0";//kenar varsa 0
                 
             }
             s=s+"\n";
         }
         return s;
     }
     public boolean yonsuzMu(){
         boolean y=true;
         for (int i = 0; i < numVertices; i++) {
             for (int j = 0; j < numVertices; j++) {
                 if(adjMatrix[i][j] != adjMatrix[j][i]){
                     y=false;
                 break;
                 }
             }
              if (y==false) 
             break;
         }
         return y;
     }
     
    
    public static void main(String[] args) {
        Graf g=new Graf(4);
        g.addEdge(0, 1);
        g.addEdge(0, 2);
        g.addEdge(1, 2);
        g.addEdge(2, 3);
        
        System.out.println(g.toString());
        
        
          
        System.out.println("yönsüz mü? "+g.yonsuzMu());
        
        
        /*
        0
       / \
      1 - 2 - 3  ->çizilen graf 
        */
    }
    
}
