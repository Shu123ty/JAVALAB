import java.util.Scanner;

public class pr5{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("enter length of array : ");
        int len = sc.nextInt();

        int arr[] = new int[len];
        for (int i = 0; i < len; i++){
            arr[i] = sc.nextInt();
        }

        int freq[] = new int[len];
        for (int i = 0; i < len; i++){
            freq[i] = 0;
        }

        
        for (int i = 0; i < len; i++){
            int cnt = 1;
            if (arr[i] == -1){
                continue;
            }
            for(int j = i+1; j < len; j++){
                if(arr[i] == arr[j]){
                    cnt++;
                    arr[j] = -1;
                } 
            }

            freq[i] = cnt;
        }

        for (int i = 0; i < len; i++){
            if (arr[i] != -1){
                System.out.println("Occurance of " + arr[i] + ": " + freq[i]);
            }
        }
    }
}