public class Loops {
    public static void main(String[] args) {

        // while loop
        // while(expression){
        // //do something
        // }

        // counting 1 to 10
        // int i = 1;
        // while(i <= 10){
        // System.out.println(i);
        // i++;
        // }

        // do while loop
        // do{
        // //do something
        // }while(expression)

        // do{
        // System.out.println(i);
        // i++;
        // }while(i <= 10);

        // for loop
        // for(initilization; termination; updation){
        // //do something
        // }

        // for(int i = 1; i <= 10; i++){
        // System.out.println(i);
        // }

        // Nested for loop

        /*
         * * * * *
         * * * * *
         * * * * *
         * * * * *
         * * * * *
         */

        // for(int i = 1; i <= 5; i++){
        // for(int j = 1; j <= 5; j++){
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        /*
         * 
         * *
         * * *
         * * * *
         * * * * *
         */

        // for (int i = 1; i <= 5; i++) {
        // for (int j = 1; j <= i; j++) {
        // System.out.print("* ");
        // }
        // System.out.println();
        // }

        // use of continue
        // for(int i = 1; i <= 10; i++){
        // if(i % 2 == 0){
        // continue;
        // }
        // System.out.println(i);
        // }

        // use of break
        // for(int i = 1; i <= 10; i++){
        // if(i == 6){
        // break;
        // }
        // System.out.println(i);
        // }

        // Labels
        outer: for (int i = 1; i <= 10; i++) {
            inner: for (int j = 1; j <= i; j++) {
                System.out.print("* ");

                if (j >= 5) {
                    break outer;
                }
            }

            System.out.println();
        }
    }
}