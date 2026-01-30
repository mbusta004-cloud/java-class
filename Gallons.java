public class Gallons {
    public static void main(String[] args){
        final int QUARTS_PER_GALLON = 4;
        int quartsNeeded = 18;

        int gallons = quartsNeeded / QUARTS_PER_GALLON;
        int quarts = quartsNeeded % QUARTS_PER_GALLON;

        System.out.println("A job that needs " + quartsNeeded + " quarts requires" +
                gallons + " gallons plus " + quarts + " quarts.");
    }
}