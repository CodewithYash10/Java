package function;

public class functionOverloading {
    public static void main(String[] args) {
        //function overloading

        System.out.println(sum(10, 20));

        System.out.println(sum(5, 6, 9));
    }

    static int sum(int a, int b){
        return a + b;
    }

    static int sum(int a, int b, int c){ //diff number of parameters
        return a + b + c;
    }

    static double sum(double a, double b){ //diff type of parameters 
        return (int)(a + b);
    }
}
