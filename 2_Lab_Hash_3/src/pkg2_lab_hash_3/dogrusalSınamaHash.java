package pkg2_lab_hash_3;

public class dogrusalSınamaHash {
    private int currentSize,maksboyut;
    private String[] keys;
    private String[] vals;

    public dogrusalSınamaHash(int kapasite) {
        currentSize=0;
        maksboyut=kapasite;
        keys=new String[maksboyut];
        vals=new String[maksboyut];
        
    }
    public void bosalt(){
        currentSize=0;
        keys=new String[maksboyut];
        vals=new String[maksboyut];
        
    }
    public int getSize(){return currentSize;}
    public boolean doluMu(){ return currentSize==maksboyut;}
    public boolean bosMu(){ return getSize()==0;}
    public boolean icerirMi(String key){return get(key)!=null;}
    private int hash(String key){return key.hashCode()%maksboyut;}
    
}
