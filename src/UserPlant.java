import java.time.LocalDate;

public class UserPlant {
    String plantName;
    LocalDate lastWatered;
    LocalDate nextWaterDate;

    public UserPlant(String plantName, LocalDate lastWatered, LocalDate nextWaterDate) {
        this.plantName = plantName;
        this.lastWatered = lastWatered;
        this.nextWaterDate = nextWaterDate;
    }

    public String getPlantName() { return plantName; }
    public LocalDate getNextWaterDate() { return nextWaterDate; }
    public void setLastWatered(LocalDate lastWatered) { this.lastWatered = lastWatered; }
    public void setNextWaterDate(LocalDate nextWaterDate) { this.nextWaterDate = nextWaterDate; }
}
