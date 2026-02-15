package methodOverloading;

public class Static_prc {

    static int show(int a){
        System.out.println("shoow your skill"+a);
        a = 40;
        return a;
    }
    static void display(){
        System.out.println("dispaly on screen");
    }
    static void display(int[] arr){
        arr[0] = 120;
        System.out.println(arr[0]);
    }

    public static void main(String[] args) {
//        Static_prc st = new Static_prc();
//        st.show(5);
//        display();
//       show();
//        int x = 50;
//        show(x);

        //In array case , it copy array by using reference
        int[] marks = {1,2,3,4,5};
        display(marks);
        System.out.println(marks[0]);

    }
}
