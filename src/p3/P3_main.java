package p3;

public class P3_main {
    public static void main(String[] args) {
        int i = -99;

        int k = -7;

        int j = 5;

        //Miniprogramm 1

        if (i < 0) {
            i = -i;
        }

        System.out.println("Betrag von i: " + i);

        //Miniprogramm 2

        System.out.println("Quadrat von k: " + (k * k));

        //Miniprogramm 3

        if (j % 2 == 0) {
            System.out.println("int j = " + j + "ist grade!");
        } else {
            System.out.println("int j = " + j + "ist ungrade!");
        }
    }
}



