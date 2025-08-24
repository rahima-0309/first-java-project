import java.util.Scanner;
import java.util.Random;
public class first{
        public static void main(String[] args) {
        Random random=new Random();
        int mynumber=random.nextInt(1,101);
        Scanner scanner = new Scanner(System.in);
        int usernumber=0;
        do{
            System.out.println("Enter a number between 1 and 100");
            usernumber=scanner.nextInt();
            if(usernumber>mynumber){
                System.out.println("Too high");
            }
            else if(usernumber<mynumber){
                System.out.println("Too low");
            }
            else{
                System.out.println("You win");
                break;
            }
        }while(usernumber>0);
        if(usernumber<0)
        {
            System.out.println("Game Over"+mynumber+"was the number");
        }
        scanner.close();



        
    }
}