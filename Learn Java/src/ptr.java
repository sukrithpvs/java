import java.util.*;

public class ptr {
    public static void main(String[] args) {
    int p=1000;
    double r=10;
    int t =0;
    double si=0;
    while(si<=p){
        si=p*r*t/100;
        t++;
        System.out.println(si);
    }
        System.out.println(t);
    }
}
