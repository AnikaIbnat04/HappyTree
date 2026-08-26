import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Map<String, PlantInfo> plantLibrary = new HashMap<>();
        plantLibrary.put("Money Plant", new PlantInfo("Money Plant", "Indoor", 7, "Indirect"));
        plantLibrary.put("Basil", new PlantInfo("Basil", "Herb", 1, "Full Sun"));
        plantLibrary.put("Rose", new PlantInfo("Rose", "Outdoor", 2, "Full Sun"));
        plantLibrary.put("Aloe Vera", new PlantInfo("Aloe Vera", "Indoor", 14, "Indirect"));
        plantLibrary.put("Mint", new PlantInfo("Mint", "Herb", 1, "Full Sun"));
        plantLibrary.put("Sunflower", new PlantInfo("Sunflower", "Outdoor", 1, "Full Sun"));
        plantLibrary.put("Cactus", new PlantInfo("Cactus", "Wild", 21, "Full Sun"));
        ArrayList<UserPlant> myPlants = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Choose a category: Indoor, Outdoor, Herb, Wild");
        String category = scanner.nextLine();

        System.out.println("You chose: " + category);
        System.out.println("Plants in " + category + ":");
        for (PlantInfo p : plantLibrary.values()) {
            if (p.getCategory().equalsIgnoreCase(category)) {
                System.out.println("- " + p.getName());
            }
        }
        System.out.println("Which plant would you like to add?");
        String chosenName = scanner.nextLine();
        PlantInfo info = null;
        for (PlantInfo p : plantLibrary.values()) {
            if (p.getName().equalsIgnoreCase(chosenName)) {
                info = p;
                break;
            }
        }
        System.out.println("When did you last water it? (format: YYYY-MM-DD, e.g. 2026-08-20)");
        String dateInput = scanner.nextLine();
        LocalDate lastWatered = LocalDate.parse(dateInput);
        LocalDate nextWaterDate = lastWatered.plusDays(info.getWaterIntervalDays());
        UserPlant newPlant = new UserPlant(info.getName(), lastWatered, nextWaterDate);
        myPlants.add(newPlant);

        System.out.println(newPlant.getPlantName() + " added! Next water date: " + newPlant.getNextWaterDate());
        if (!nextWaterDate.isAfter(LocalDate.now())) {
            System.out.println("⚠️ " + newPlant.getPlantName() + " is overdue for watering! (was due " + nextWaterDate + ")");
            System.out.println("Water it now? (yes/no)");
            String answer = scanner.nextLine();

            if (answer.equalsIgnoreCase("yes")) {
                LocalDate today = LocalDate.now();
                LocalDate newNextWaterDate = today.plusDays(info.getWaterIntervalDays());

                newPlant.setLastWatered(today);
                newPlant.setNextWaterDate(newNextWaterDate);

                System.out.println(newPlant.getPlantName() + " watered! Next reminder: " + newPlant.getNextWaterDate());
            }
        } else {
            System.out.println(newPlant.getPlantName() + " is fine for now.");
        }
    }
}