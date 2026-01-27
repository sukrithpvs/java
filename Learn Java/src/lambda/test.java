package lambda;

public class test {
    public static void main(String[] args) {
        person p=new person();
        p.greet();
        greeting g= new greeting() {
            public void greet() {
                System.out.println("helli");
            }

        };
        notable n=()->{
            System.out.println(" i am note");
        };

        eatable e=()->{
            System.out.println("you can eat it");
        };
        e.eat();

    }
}
