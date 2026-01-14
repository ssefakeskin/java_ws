package pkg11.ınterface;

public class YayinYap {

    public static void yayinYap(Cihaz[] cihazlar) {
        for (int i = 0; i < cihazlar.length; i++) {
            Cihaz cihaz = cihazlar[i];
            cihaz.ac();
            cihaz.goster("TEST YAYINI");
            cihaz.kapat();

        }
    }

    public static void main(String[] args) {
        Cihaz c1 = new TV();
        Cihaz c2 = new LCD();
        Cihaz c3 = new Projector();
        Cihaz[] dizi = new Cihaz[3];
        dizi[0] = c1;
        dizi[1] = c2;
        dizi[2] = c3;
        YayinYap.yayinYap(dizi);

    }

    interface Cihaz {

        void ac();

        void kapat();

        void goster(String yazi);

    }

    class TV implements Cihaz {

        public void ac() {
            System.out.println("TV acildi");
        }

        public void kapat() {
            System.out.println("TV kapandi");
        }

        public void goster(String yazi) {
            System.out.println("TV gosteriyor" + yazi);
        }
    }

    class LCD implements Cihaz {

        public void ac() {
            System.out.println("LCD acildi");
        }

        public void kapat() {
            System.out.println("LCD kapandi");
        }

        public void goster(String yazi) {
            System.out.println("LCD gosteriyor" + yazi);
        }

        class Projector implements Cihaz {

            public void ac() {
                System.out.println("Projector acildi");
            }

            public void kapat() {
                System.out.println("Projector kapandi");
            }

            public void goster(String yazi) {
                System.out.println("Projector gosteriyor" + yazi);
            }
        }

    }

}
