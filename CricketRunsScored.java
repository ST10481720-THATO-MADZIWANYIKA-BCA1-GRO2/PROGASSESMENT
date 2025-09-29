
package runapplication;


public class CricketRunsScored extends Cricket {
   
    public CricketRunsScored (String Batsman, String Stadium, int RunsScored ){
        super(Batsman, Stadium, RunsScored);
    }
    
    public String printReport(){
        return "BATSMAN RUNS SCORED REPORT:\n" +
                "--------------------------\n" +
                "CRICKET PLAYER: " + Batsman + 
                "\nSTADIUM: " + Stadium +
                "\nTOTAL RUNS SCORED: " + RunsScored;
                
    }
    
    
}
