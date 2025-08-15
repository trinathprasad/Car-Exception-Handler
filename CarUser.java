import java.util.Scanner;

public class CarUser {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the choice.");
    int choice = Integer.parseInt(sc.nextLine());
    try (sc) {

      switch (choice) {
        case 1: {
          try {
            System.out.println("Enter Go/Stop:");
            String carStop = sc.nextLine();
            CarTest.stop(carStop);
          } catch (CarStoppedException e) {
            System.out.println(e.getMessage());
          }
        }
          break;
        case 2: {
          try {
            System.out.println("Enter move/punchur:");
            String carPunchured = sc.nextLine();
            CarTest.puncture(carPunchured);
          } catch (CarPunctureException e) {
            System.out.println(e.getMessage());
          }

        }
          break;
        case 3: {
          try {
            System.out.println("Enter temperature of car:");
            int carTemp = sc.nextInt();
            CarTest.carHeat(carTemp);
          } catch (CarHeatException e) {
            System.out.println(e.getMessage());
          }

        }
          break;
        default:
          System.out.println("Invalid Input");
      }
    } catch (NumberFormatException e) {
      System.out.println("Enter only [1/2/3]");
    }

  }

}
