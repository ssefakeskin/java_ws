package pkg2_lab_patch_2;

public class HashMap {
    Dugum[] table;
    int TABLE_SİZE;

    public HashMap(int TABLE_SİZE) {
        this.TABLE_SİZE = TABLE_SİZE;
        table=new Dugum[TABLE_SİZE];
        for (int i = 0; i < TABLE_SİZE; i++) {
            table[i]=null;
        }
    }
    public int get(int key){
        int hash=(key%TABLE_SİZE);
        if (table[hash]==null) {
            return -1;
        }
        else{
            Dugum entry=table[hash];
            while (entry!=null && entry.getKey()!=key) {                
                entry=entry.getNext();
            }
            if (entry==null) {
                return -1;
            }
            else{
                return entry.getValue();
            }
        }
    }
    public void goster(){
        for (int i = 0; i < table.length; i++) {
            if (table[i]!=null) {
                Dugum tmp=table[i];
                while (tmp!=null) {                    
                    System.out.print(tmp.getKey()+"-"+tmp.getValue()+"->");
                    tmp=tmp.next;
                }
                System.out.println("");
            }
        }
    }
    public void put(int key,int value){
        int hash=(key%TABLE_SİZE);
        if (table[hash]==null) {
            table[hash]=new Dugum(key, value);
        }
        else{
            Dugum entry=table[hash];
            while (entry.getNext()!=null && entry.getKey()!=key) {                
                entry=entry.getNext();
            }
            if (entry.getKey()==key) {
                entry.setValue(value);
            }else{
                entry.setNext(new Dugum(key,value));
            }
        }
    }
    public void remove(int key){
        int hash=(key%TABLE_SİZE);
        if (table[hash]!=null) {
            Dugum prevEntry=null;
            Dugum entry=table[hash];
            while (entry.getNext()!=null && entry.getKey()!=key) {                
                prevEntry=entry;
                entry=entry.getNext();
            }
            if (entry.getKey()==key) {
                if (prevEntry==null) {
                    table[hash]=entry.getNext();
                }else{
                    prevEntry.setNext(entry.getNext());
                }
                
            }
        }
    }
    
    
}
