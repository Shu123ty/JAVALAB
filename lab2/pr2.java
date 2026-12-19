

public class pr2{
    public static void main(String[] args){
        
        int even = 0;
        int odd = 0;
        int len = args.length;

        for (int i = 0; i < len; i++){
            int checker = Integer.parseInt(args[i]);
            if (checker % 2 == 0){
                even++;
            }
            else{
                odd++;
            }
        }

        System.out.println("even = " + even);
        System.out.println("odd = " + odd);
    
    }
}