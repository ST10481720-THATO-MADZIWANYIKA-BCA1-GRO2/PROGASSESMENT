
package runapplication;


public abstract class Cricket implements iCricket {
    protected String Batsman;
    protected String Stadium;
    protected int RunsScored;
    
    public Cricket(String Batsman, String Stadium, int RunsScored){
        this.Batsman = Batsman;
        this.Stadium = Stadium;
        this.RunsScored = RunsScored;

    }
    @Override
    public String getBatsman(){
        return Batsman;
    }
    @Override
    public String getStadium(){
        return Stadium;
    }
    @Override
    public int getRunsScored(){
        return RunsScored;
    }
}
