package pkg2_lab_pair_1;

public class Main {
    public static void main(String[] args) {
        Hashtable t=new Hashtable(10);
        t.put(1, 5);                            //keye göre mod alıp yerleştirir
        t.put(14, 28);
        t.put(12, 23);
        t.put(22, 33);
        for (int i = 0; i < t.map.length; i++) {
            if (t.map[i]!=null) {
                System.out.println(i+"."+t.map[i].getKey()+
                        "-"+t.map[i].getValue());
            }
        }
    }
    
}
