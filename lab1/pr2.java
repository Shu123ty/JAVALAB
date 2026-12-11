public class pr2{
    public static void main(String[] args){
        int marks = 75;

        if (marks >= 90){
            System.out.println("O");
        }
        else if (marks >= 80 && marks <= 89){
            System.out.println("E");
        }
        else if (marks >= 70 && marks <= 79){
            System.out.println("A");
        }
        else if (marks >= 60 && marks <= 69){
            System.out.println("B");
        }
        else{
            System.out.println("C");
        }
    }
}