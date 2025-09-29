
package runsapp;


public class RunsApp {

 
    public static void main(String[] args) {
        
        // Batsmen (columns) and stadiums (rows)
        String[] batsmen = {"JACQUES KALLIES", "HASHIM AMLA", "AB DE VILLIERS"};
        String[] stadiums = {"KINGSMEAD", "ST GEORGES", "WANDERERS"};

        // Multi-dimensional array holding runs
        int[][] runs = {
            {5000, 3000, 2600},  // KINGSMEAD
            {3500, 3700, 3900},  // ST GEORGES
            {6200, 5000, 5200}   // WANDERERS
        };
       // Display table header
        System.out.print("\t");
        for (String b : batsmen) {
            System.out.print(b + "\t");
        }
        System.out.println();

        // Display runs for each stadium
        for (int i = 0; i < stadiums.length; i++) {
            System.out.print(stadiums[i] + "\t");
            for (int j = 0; j < batsmen.length; j++) {
                System.out.print(runs[i][j] + "\t");
            }
            System.out.println();
        }
        
          System.out.println("\n Highest runs scored per STADIUM ");
        for (int i = 0; i < stadiums.length; i++) {
            int maxRuns = runs[i][0];
            String topBatsman = batsmen[0];

            for (int j = 1; j < batsmen.length; j++) {
                if (runs[i][j] > maxRuns) {
                    maxRuns = runs[i][j];
                    topBatsman = batsmen[j];
                }
            }

            System.out.println(stadiums[i] + ": " + topBatsman + " (" + maxRuns + ")");
        }

        System.out.println("\n Total by each BATSMAN ");
        for (int j = 0; j < batsmen.length; j++) {
            int total = 0;
            for (int i = 0; i < stadiums.length; i++) {
                total += runs[i][j];
            }
            System.out.println(batsmen[j] + ": " + total);
        }
    }
    }
    

