import java.util.*;


public class switchnum {
    public static void main(String[] args) {


        int a = 10, b = 5;
        System.out.println("enterthe opertaoin");
        Scanner scn = new Scanner(System.in);
        String name = scn.nextLine();

        switch (name) {
            case "a":
                System.out.println(a + b);
                break;
            case "s":
                System.out.println(a - b);
                break;
            case "m":
                System.out.println(a * b);
                break;
            case "d":
                System.out.println(a / b);
        }


    }
}
