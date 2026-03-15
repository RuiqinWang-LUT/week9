public class ChampionshipStatistics {

    public static double calculateAveragePointsPerDriver() {

        ChampionshipManager manager = ChampionshipManager.getInstance();

        if (manager.getDrivers().size() == 0) {
            return 0;
        }

        int total = 0;

        for (Driver d : manager.getDrivers()) {
            total += d.getTotalPoints();
        }

        return (double) total / manager.getDrivers().size();
    }

    public static int countTotalRacesHeld() {

        return ChampionshipManager.getTotalRaces();
    }
}