package overiding;
//In overriding , both parent and child class has same access modifier or
//bigger than parent class access modifier , we can declare to the child class
//public > protected > default > private

//static method , private method and final method , we can not be overridden

class Student1{
    protected void activity(int age){
        System.out.println("Student1 activity");
    }
}

class Student2 extends Student1{
     public void  activity(int age){
        System.out.println("Student2 activity");
    }
}
public class Access_modifier {
    //@Override
    public static void main(String[] args) {
        Student2 st = new Student2();
        st.activity(25);

    }
}
