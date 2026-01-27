public class testexception {
    public static void main(String[] args){
       try{
           int x=0;
           int y=0;
           int z=y/x;
           int [] num = new int[5];
           num[2]=100;

       }catch(ArithmeticException e){
           System.out.println("something went wrong");
       }catch(ArrayIndexOutOfBoundsException e){
           System.out.println("array issue");
       } catch (Exception e) {
           System.out.println("some exception raised");
       }
    }
}


