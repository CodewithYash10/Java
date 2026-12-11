package function;

public class function {
    public static void main(String[] args) {
        // function
        greet();

        sayHello("Yash"); //Argument

        System.out.println(getNum());

        System.out.println(multiply (10, 2));
    }




    // no input.. no output
    static void greet() {
        System.out.println("Hello");
    }

    // input.. no output
    static void sayHello(String name) {
        System.out.println("Hello " + name);
    }

    //no input.. output
    static int getNum(){
        return 10;
    }

    //input.. output
    static int multiply(int a, int b){
        return (a * b);
    }

}