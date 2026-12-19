


public class pr1{
    public static void main(String[] args){
        
        int num1 = Integer.parseInt(args[0]);
        int num2 = Integer.parseInt(args[1]);
        int num3 = Integer.parseInt(args[2]);
        

        if (num1 > num2 && num1 > num3){
            System.out.println("largest: " + num1);
        }
        else if (num2 > num1 && num2 > num3){
            System.out.println("largest: " + num2);
        }
        else{
            System.out.println("largest: " + num3);
        }        
    }
}