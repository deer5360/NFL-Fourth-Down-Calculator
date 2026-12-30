public class FourthDownPlay
{
    private int yardsNeeded, yardsToEndzone, yardsGained;
    private boolean converted;
    private String offensiveTeam;
    private String defensiveTeam;

    public FourthDownPlay(int yN, int yTE, int yG, boolean con, String teamO, String teamD)
    {
        yardsNeeded = yN;
        yardsToEndzone = yTE;
        yardsGained = yG;
        converted = con;
        offensiveTeam = teamO;
        defensiveTeam = teamD;
    }

    public int getYardsNeeded() {
        return yardsNeeded;
    }

    public int getYardsToEndzone() {
        return yardsToEndzone;
    }

    public String getOffensiveTeam() {
        return offensiveTeam;
    }

    public String getDefensiveTeam() {
        return defensiveTeam;
    }

    public int getYardsGained() {
        return yardsGained;
    }

    public boolean isConverted() {
        return converted;
    }
}
