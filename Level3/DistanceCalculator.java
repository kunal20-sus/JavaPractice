// Program to calculate total distance

public class DistanceCalculator {

    public static void main(String[] args) {

        double distanceFromToVia = 120.5;
        double distanceViaToFinalCity = 80.3;

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        System.out.println("Distance From To Via = " + distanceFromToVia);
        System.out.println("Distance Via To Final City = " + distanceViaToFinalCity);
        System.out.println("Total Distance = " + totalDistance);
    }
}