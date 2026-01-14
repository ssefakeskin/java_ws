package pkg8.diziler;

public class slaytornek1 {
    public static void main(String[] args) {
        int[] dizi = new int[10];
for (int i = 0; i < dizi.length; i++) {
    dizi[i] = (int)(Math.random() * 100);
}
System.out.println("Orijinal dizi:");
for (int eleman : dizi) {
    System.out.print(eleman + " ");
}
System.out.println("");

for (int i = 0, j = dizi.length - 1; i < j; i++, j--) {
    int ara = dizi[i];
    dizi[i] = dizi[j];
    dizi[j] = ara;
}
System.out.println("Ters çevrilmiş dizi:");
for (int eleman : dizi) {
    System.out.print(eleman + " ");
    }
    }
}
