package overiding;
//In overriding , return type must be same
class School{
    void add(){
        System.out.println("Addition");
    }
}
class College extends School{
    @Override
    void add(){
        System.out.println("addition of add");
    }
}
public class Return_type {
    public static void main(String[] args) {

    }
}
