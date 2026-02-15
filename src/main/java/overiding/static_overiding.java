package overiding;
//static method can not be overide in java and also main method also we can not be overide
//constructor and private method can not be override

class Student{
    static void add(int a){
//        return a;
        System.out.println(a);
    }

    public static void main(String[] args) {

    }
}
public class static_overiding extends Student {
    //@Override
    //    static void add(int a){
//        System.out.println(a);
//    }

    public static void main(String[] args) {

    }
}
