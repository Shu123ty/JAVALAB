import java.util.Scanner;

public class pr3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter length of array : ");
        int len = sc.nextInt();

        int arr[] = new int[len];
        for (int i = 0; i < len; i++){
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < len; i++){
            for (int j = i+1; j < len - i -1; j++){
                if (arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

        for (int i = 0; i < len; i++){
            System.out.print(arr[i] + " ");
        }



    }
}