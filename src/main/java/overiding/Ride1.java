package overiding;

class Ride2{
    void r1(){
        System.out.println("r1 method");
    }
    void r2(int a){
        System.out.println("r2 method of ride2");
    }
}
class  Ride3 extends Ride2{
    void r1(){
        System.out.println("r1 method of ride3");
    }
    void r2(int a){
        System.out.println("r2 method of ride3");
    }
}
public class Ride1 {
    public static void main(String[] args) {
        Ride3 r3 = new Ride3();
//        r3.r1();
//        r3.r2();
        r3.r1();
        r3.r2(5);
    }
}
