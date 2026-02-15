package methodOverloading;
//In same class , more than one method with same name  but diffrent parameter
public class Method1 {
    public void display(int a,int b){
        System.out.println(a+b);
    }

    public void display(int a,long b){//diffrent paraameter but same method name
        System.out.println(a-b);
    }
    public void display(int a,int b,int c){
        System.out.println(a+b+c);
    }
//    public void display(int a,long b){//diffrent paraameter but same name method
//        System.out.println(a-b);
//    }

//    public static void main(String[] args) {
//        Method1 m1 = new Method1();
//        m1.display(6,2);
//        m1.display(9,0);
  //  }

}
//class Method2 extends Method1{//In overloading we can not  be inherite class
//    @Override
//    public void display(int a,int b,int f){
//        System.out.println(a*b);
//    }
//}
