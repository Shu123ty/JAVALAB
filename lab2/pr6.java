import java.util.Scanner;

public class pr6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of matrix: ");
        int Size = sc.nextInt();

        int mat[][] = new int[Size][Size];
        for (int i = 0; i < Size; i++){
            for(int j = 0; j < Size; j++){
                mat[i][j] = sc.nextInt();
            }
        }

        int left = 0;
        for (int i = 0; i < Size; i++){
            for(int j = 0; j < Size; j++){
                if (i == j){
                    left = left + mat[i][j];
                }
            }
        }

        int right = 0;
        for (int i = 0; i < Size; i++){
            for(int j = 0; j < Size; j++){
                if (i + j == 2){
                    right = right + mat[i][j];
                }
            }
        }

        System.out.println("Left = " + left);
        System.out.println("Right = " + right);

    }
}