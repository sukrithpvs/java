package staticfinal;

public class finalsample {
    int x;
    // final members must be intiazlied at the time of declartion or In every constructor
    final int y=10;
    final int z;
    static final int myval=300;

    public finalsample(){
        z=10;
    }
    public  finalsample(int temp){
        z=temp;
    }

}
