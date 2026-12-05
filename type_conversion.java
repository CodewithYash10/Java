public class type_conversion {
    public static void main(String[] args){

        // byte to int
        byte b = 10;
        // System.out.println(b);
        int i = b;
        System.out.println(i);


        // int to byte
        int num = 300;
        byte num1 = (byte) num;
        System.out.println(num1);


        // char to int
        char c = 'a';
        int a;
        a = (int)c;
        System.out.println(a);


        // float to int
        float f = 8.25f;
        int q;
        q = (int)f;
        System.out.println(q);
    }
}
