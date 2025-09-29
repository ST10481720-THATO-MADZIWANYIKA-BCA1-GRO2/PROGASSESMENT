
package runapplication;
import java.util.Scanner;

public class RunApplication {

   
    public static void main(String[] args) {
        String Batsman = " ";
        String Stadium = " ";
        int RunsScored = 0;
        
        
        Scanner scanner = new Scanner(System.in);
        CricketRunsScored cr = new CricketRunsScored(Batsman, Stadium, RunsScored);
        System.out.println("ENTER BATSMAN NAME: ");
        cr.Batsman = scanner.nextLine();
        System.out.println("ENTER STADIUM: ");
        cr.Stadium = scanner.nextLine();
        System.out.println("ENTER RUNS SCORED: ");
        cr.RunsScored = scanner.nextInt();
        
        System.out.println(cr.printReport());
    }
    
}
