import java.util.Scanner;
class DoubleDArray {
    public static void main(String [] args) {
        Scanner sc = new Scanner(System.in);
        int [][] matrix = new int[2][2];
        
        System.out.println("Enter matrix elements : ");
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[i].length; j++) {
                matrix[i][j] = sc.nextInt();
                System.out.print(matrix[i][j] + " "); // print in same row
            }
            System.out.println(); // move to next row
        }
    } 
}

