package staticfinal;

public class staticsample {
    int x;
    static  int y;


    public static void show(){
        System.out.println(y);

    }

    public void display(){
        y++;
        System.out.println(x);
        System.out.println(y);
    }

}
