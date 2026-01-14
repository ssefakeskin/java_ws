package AhmetCinar1;
public class metodlar {
   
     public static String dondur(String [][] s){
            String ilk=s[0][0];
            for (int i = 0; i < s.length; i++) {//satır
                for (int j = 0; j < s[0].length; j++) {//sütun
                    if (ilk.compareTo(s[i][j])>0)  ilk=s[i][j];//compareTo:sözlüksel olarak karşılaştırmak için 
                }
            }
                    
                    return ilk;
                }
     
     public static int kac_adet(int[] a,int sayac,int i){
         if (i>=a.length) {
             return sayac;
         }
         if (a[i]==5) {
             sayac++;
         }
         return kac_adet(a, sayac, ++i);
     }
     
    public static void main(String[] args) {
        //kendisine parametre olarak gelen bir iki boyutlu String dizisi içinde sözlüklte
        //en önce gelen stringi bulup geri döndüren metodu yazınız
       String s [][]={{"ali","veli","aaa"},{"osman","ayse","fatma"}};
        System.out.println("en onde gelen string = "+dondur(s)+"dır");
        //recursive kendisine parametre olarak gelen tek boyutlu sayısal dizi içinde 5 sayısından kaç tane vardır?
        int a[]={1,2,3,4,5,6,5,5,2,4,5,4,3,3};
        System.out.println("dizideki 5 lerin sayısı: "+kac_adet(a, 0, 0));
            }
            
        }
    
            
    

