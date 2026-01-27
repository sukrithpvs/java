package ps;

public class employee implements extraspe {
    String name;
    private int empid;

    public void performwork(){
        System.out.println("employess should do work properly");
    }

    @Override
    public void extra() {
        System.out.println("some employes can deliver pizza");

    }
}
