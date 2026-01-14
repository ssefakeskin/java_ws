package pkg8.diziler;

public class toplamTargetProblem {
    public static void main(String[] args) {
        int[]dizi={2,7,11,15,3};
        int target=18;
        for (int i = 0; i < dizi.length; i++) {
            for (int j = i+1; j < dizi.length; j++) {
                if (dizi[i]+dizi[j]==target) {
                    System.out.println(dizi[i]+"+"+dizi[j]+"="+target);
                }
            }
        }
    }
    
}
