package overiding;

//1) What will be the output of the following program?

class A
{

}

class B extends A
{

}

class C extends B
{

}





public class Problem1 {
    static void overloadedMethod(A a)
    {
        System.out.println("ONE");
    }

    static void overloadedMethod(B b)
    {
        System.out.println("TWO");
    }

    static void overloadedMethod(Object obj)
    {
        System.out.println("THREE");
    }

    public static void main(String[] args)
    {
        B b = new B();

        overloadedMethod(b);
    }
}

