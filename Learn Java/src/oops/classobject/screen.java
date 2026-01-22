package oops.classobject;

public class screen {
    String brand;
    int height;
    int width;
    String distype;
    String power;

    public void display(){
        System.out.println("b"+brand+"h"+height);
    }
    public double size(int h,int b){
        double size = Math.sqrt(h*h + b*b);

        return size;
    }


}
