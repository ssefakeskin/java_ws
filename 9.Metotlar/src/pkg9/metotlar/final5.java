package pkg9.metotlar;

public class final5 {
    public static void main(String[] args) {
        String[][]dizi={{"Sefa01","Sefa","Sefaa"},{"Eray61","Eray31","Eray62"},{"Emir","Emiir","Emir0"}};
        rakamOlmayanlar(dizi);
    }
    public static void rakamOlmayanlar(String[][]dizi){
       char[] rakamlar = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9'};

        boolean varMi=false;
        for (int i = 0; i < dizi.length; i++) {
            for (int j = 0; j < dizi[i].length; j++) {
                for (int k = 0; k < dizi[i][j].length(); k++) {
                    for (int l = 0; l < rakamlar.length; l++) {
                        if (dizi[i][j].charAt(k)==rakamlar[l]) {
                            varMi=true;
                        }
                        else
                            varMi=false;
                    }
                   
                } 
                 if (varMi==false) {
                        System.out.println(dizi[i][j]);
                    }
            }
        }
        
        
    }
}
