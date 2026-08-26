public class PlantInfo {
    String name;
    String category;
    int waterIntervalDays;
    String sunlightNeed;

    public PlantInfo(String name, String category, int waterIntervalDays, String sunlightNeed) {
        this.name = name;
        this.category = category;
        this.waterIntervalDays = waterIntervalDays;
        this.sunlightNeed = sunlightNeed;
    }

    public String getName() { return name; }
    public int getWaterIntervalDays() { return waterIntervalDays; }
    public String getCategory() { return category; }

}
