package function;

public class chainingInfunction {
    public static void main(String[] args) {
        //chanining in function
        fun();
    }

    static void fun(){
        fun2();
        System.out.println("Hii");
    }

    static void fun2(){
        fun3();
        System.out.println("How are you");
    }

    static void fun3(){
        System.out.println("bye");
    }
}
