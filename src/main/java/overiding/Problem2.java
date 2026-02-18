package overiding;

class X
{
    void method(int a)
    {
        System.out.println("ONE");
    }

    void method(double d)
    {
        System.out.println("TWO");
    }
}

class Y
{
   // @Override
//    void method(int d)
//    {
//        System.out.println("THREE");
//    }
    void method(double d)
    {
        System.out.println("four");
    }
//    void method(float d)
//    {
//        System.out.println("five");
//    }
    void method(long d)
    {
        System.out.println("six");
    }
}

public class Problem2
{
    public static void main(String[] args)
    {
        new Y().method(100);
    }
}


