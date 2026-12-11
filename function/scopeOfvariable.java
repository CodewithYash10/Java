package function;

public class scopeOfvariable {

    static String name = "Yash"; //global variable
    public static void main(String[] args) {
        int x = 10;
        int y = 20; //local variable --> we cannot use local variale outside this block...

        System.out.println(name);

    }
}
