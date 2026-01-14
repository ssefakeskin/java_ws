package pkg8.diziler;

public class ikiDizidekiFarklıElamanlarıTekDiziYapma {
    public static void main(String[] args) {
        //dizi1={1,5,6,7}
        //dizi2={2,5,8,9,11}
        //sonuc={1,2,5,6,7,8,9,11}
        int[]dizi1={1,5,6,7};
        int[]dizi2={2,5,8,9,11};
        int[]sonuc=new int[dizi1.length+dizi2.length];
        for (int i = 0; i < dizi1.length; i++) {
            sonuc[i]=dizi1[i];
        }
        for (int i = dizi1.length; i < dizi1.length+dizi2.length; i++) {
            boolean varMi=false;
            for (int j = 0; j < dizi2.length; j++) {
                for (int k = 0; k < 10; k++) {
                    if (dizi2[j]==dizi1[k]) {
                        varMi=true;
                    }
                    else
                        varMi=false;
                }
                if (varMi==false) {
                    sonuc[i]=dizi2[j];
                }
            }
        }
        
        for(int elaman:sonuc){
            System.out.print(elaman+" ");
        }
        
    }
    
}
