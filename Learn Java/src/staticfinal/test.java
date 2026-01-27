package staticfinal;

public class test {
   public  static void main(String[] args) {
//       staticsample obj = new staticsample();
//       obj.x=10;
//       System.out.println(++obj.x);
//       staticsample obj1= new staticsample();
//       obj1.x=20;
//       System.out.println(++obj1.x);
       staticsample.y=100;
       staticsample.y++;
       System.out.println(staticsample.y);
       staticsample.y++;
       System.out.println(staticsample.y);

       staticsample.show();

       finalsample obj3= new finalsample();
      // finalsample.y=100;
       System.out.println(obj3.z);

       finalsample obj4= new finalsample(20);
       System.out.println(obj4.z);


       System.out.println(finalsample.myval);
   }
}
