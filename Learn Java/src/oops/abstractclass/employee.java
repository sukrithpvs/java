package oops.abstractclass;

public class employee extends person implements plaer,artist {
    @Override
    public void dosomething(){
        System.out.println("employee wors more");
    }

    @Override
    public void dosomethingelse() {
        System.out.println("employee");
    }

    @Override
    public void doart() {
        System.out.println("emloyess may be interseted in someforms");
    }

    @Override
    public void doplay() {
        System.out.println("employess participate in games");

    }

    @Override
    public void coach() {
        System.out.println("eployess are also coaches");
    }
}
