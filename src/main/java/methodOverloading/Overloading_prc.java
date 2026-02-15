package methodOverloading;
class prc{
    static void grit(){
        System.out.println("Method one");
    }
    static void grit(int age){
        System.out.println("Method two "+age);
    }
    String grit(String name){
        System.out.println(name);
       String name3 = name + name;
        return name3;
    }
//    int grit(int d){
//        return d;
//    }
    void grit(String name,int mark){
        System.out.println(name+","+mark);
    }

//    public static void main(String[] args) {
//        grit();
//        grit(5);
//    }

}

public class Overloading_prc {
    public static void main(String[] args) {
//        prc.grit();
//        prc.grit(4);

        prc p = new prc();
        p.grit("ram");
        p.grit("ndk",66);
    }
}
