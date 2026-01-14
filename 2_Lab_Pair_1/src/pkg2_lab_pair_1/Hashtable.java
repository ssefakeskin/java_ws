package pkg2_lab_pair_1;

public class Hashtable {
    int N;
    Pair[]map=null;

    public Hashtable(int N) {
        map=new Pair[N];
        this.N = N;
        for (int i = 0; i < N; i++) {//hastableın tüm pozisyonlarını null ayarlar
            map[i]=null;
        }
    }
    public void put(int key,int value) throws HashtableException{
        int hash=key%N;
        int count=0;
        
        while (map[hash]!=null&&map[hash].getKey()!=key) {
            hash=(hash+1)%N;
            if (count==N) {
                throw new HashtableException("Tablo Dolu");
            }
            count++;
        }
        map[hash]=new Pair(key,value);
    }
    public int get(int key) throws HashtableException{
        int hash=key%N;
        int count=0;
        while (map[hash]!=null&&map[hash].getKey()!=key) {     
            hash=(hash+1)%N;
            if (count==N) {
                throw new HashtableException("Tabloda eslesen anahtar yok");
            }
            count++;
        }
        if (map[hash]==null) {
            throw new HashtableException("Tabloda eslesen anahtar yok");
        }
        return map[hash].getValue();
    }
    
}
