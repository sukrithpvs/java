package oops.abstractclass;

public class test {
    public static void main(String[] args) {
        person p1= new employee() ;
        p1.dosomething();
        p1.dosomethingelse();
        p1.show();

        employee e1= new employee();
        e1.doplay();

        p1.doplay();

    }
}
