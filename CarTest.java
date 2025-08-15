public class CarTest {

  public static void stop(String carStop) throws CarStoppedException {
    if (carStop.equalsIgnoreCase("Stop")) {
      throw new CarStoppedException("Car stopped for some reason.");
    } else {
      System.out.println("Car not stalled.");
    }
  }

  public static void puncture(String carPunchured) throws CarPunctureException {
    if (carPunchured.equalsIgnoreCase("puncture")) {
      throw new CarPunctureException("Car is punctured.");
    } else {
      System.out.println("Car not punctured.");
    }

  }

  public static void carHeat(int carTemp) throws CarHeatException {
    if (carTemp > 50) {
      throw new CarHeatException("Car is heated more than 50 degrees Celsius.");
    } else {
      System.out.println("Car temperature normal.");
    }

  }
}
