package corpora.modid.util;

import corpora.modid.Corpora;
import corpora.modid.util.config.ConfigManager;

public class XpCostCalculator {
    public static int FindCost(
            int distance
    ){
        int cost = 0;
        int mode = ConfigManager.getConfig().costMode;


        if (distance <= ConfigManager.getConfig().costFreeRange){
            Corpora.LOGGER.info("returning 0 because within free range: {}", distance );
            return cost;
        }

        distance = distance - ConfigManager.getConfig().costFreeRange;




        if (mode == 0){
            cost = ConfigManager.getConfig().tpXpCostFlat;
        } else if (mode==1) {
            int step = ((ConfigManager.getConfig().serverBlockMaxRange * 2)/5);
            for (int i=0; i<5; i++){
                if (inRange(step * i, (step*(i+1)), distance)){
                    cost = ConfigManager.getConfig().tpXpCostStages * (i+1);
                }
            }

        } else if (mode==2) {
            cost = (int)(distance * ConfigManager.getConfig().tpXpCostPercentage);
        }else {
            Corpora.LOGGER.error("config costMode is not a valid value: {}", mode);
        }

        return cost;
    }





    private static Boolean inRange(double a, double b, double c){
        return c >= a && c < b;
    }



}
