import java.util.Scanner;

class Counter{
    static int count = 0;

    Counter(){
        count++;
    }

    static void display(){
        System.out.println(count);
    }
}

public class pr4{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter counter of static variable: ");
        int cnt = sc.nextInt();

        for(int i = 0; i < cnt; i++){
            Counter count = new Counter();
        }

        Counter.display();

    }
}
