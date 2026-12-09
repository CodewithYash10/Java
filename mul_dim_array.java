public class mul_dim_array {
    public static void main(String[] args) {
        //multidimensional array..
        // int [][]arr = new int [2][3]; //row,col
        // arr[0][0] = 10;
        // arr[0][1] = 5;
        // arr[0][2] = 6;

        // arr[1][0] = 9;
        // arr[1][1] = 8;
        // arr[1][2] = 2;

        //print the value
        // for(int row = 0; row < arr.length; row++){
        //     for(int col = 0; col < arr[row].length; col++){
        //         System.out.print(arr[row][col] + " ");
        //     }
        //     System.out.println();
        // }

        //other way to declare the mul dim array
        // int arr[][] = new int [3][];

        // arr[0] = new int [2];
        // arr[1] = new int [3];
        // arr[2] = new int [1];

        // arr[0][0] = 10;
        // arr[0][1] = 5;

        // arr[1][0] = 6;
        // arr[1][1] = 4;
        // arr[1][2] = 8;

        // arr[2][0] = 9;

        //printing the value
        // for(int i = 0; i < arr.length; i++){
        //     for(int j = 0; j < arr[i].length; j++){
        //         System.out.print(arr[i][j] + " ");
        //     }
        //     System.out.println();
        // }

        //1-D
        // int arr[] = {2, 3, 6, 5};
        // for(int i = 0; i < arr.length; i++){
        //     System.out.println(arr[i]);
        // }

        //2-D
        // int [][] arr = {
        //     {2, 3, 5},
        //     {2, 6, 9},
        //     {9, 5, 8}
        // };
        // for(int row = 0; row < arr.length; row++){
        //     for(int col = 0; col < arr[row].length; col++){
        //         System.out.print(arr[row][col] + " ");
        //     }
        //     System.out.println();
        // }

        //string
        String firstName = "Yash";
        String lastName = "Dubey";

        String fullName = firstName + " " + lastName;

        System.out.println(fullName);  // Yash Dubey
    }
}
