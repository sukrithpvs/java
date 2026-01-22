package oops.classobject;

public class testscreen {
    public static void main(String[] args) {
        screen s=new screen();
        s.brand="sony";
        s.height=12;
        s.width=6;
        s.distype="oled";
        s.power="electircity";

        s.display();
        System.out.println(s.size(s.height,s.width));
    }
}


