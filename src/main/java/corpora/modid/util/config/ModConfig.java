package corpora.modid.util.config;

public class ModConfig {

    public int serverBlockMaxRange = 2000;
    public int costMode = 2; //cost mode switch. 0 = flat cost, 1 = stages, 2 = percentage
    public int costFreeRange = 10; //range you can tp to a shell from without costing xp
    public int tpXpCostFlat = 2;
    public int tpXpCostStages = 1; //number of xp cost increase per stage (5 total stages)
    public double tpXpCostPercentage = 0.05; //tp cost multiplier (used as in number of blocks between you and shell X multiplier


}
