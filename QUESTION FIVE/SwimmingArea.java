/**
 * SwimmingArea class for managing the swimming pool facilities at Speke Apartments
 * Extends AccommodationArea with swimming pool-specific functionality
 */
public class SwimmingArea extends AccommodationArea {
    private int maxCapacity;
    private double waterTemperature;
    private boolean poolCleaningMode;
    private String[] safetyEquipment;
    
    public SwimmingArea() {
        super("Swimming Area");
        this.maxCapacity = 30; // Maximum capacity for swimming area safety
        this.waterTemperature = 26.0; // Default temperature in Celsius
        this.poolCleaningMode = false;
        this.safetyEquipment = new String[]{
            "Life Rings", "First Aid Kit", "Emergency Phone", 
            "Pool Vacuum", "Chemical Testing Kit"
        };
    }
    
    /**
     * Add occupants with capacity and safety checks
     * @param count Number of occupants to add
     */
    @Override
    public void addOccupants(int count) {
        if (count > 0 && !poolCleaningMode && (occupantCount + count) <= maxCapacity) {
            super.addOccupants(count);
        }
    }
    
    /**
     * Check if swimming area is at capacity
     * @return true if at maximum capacity
     */
    public boolean isAtCapacity() {
        return occupantCount >= maxCapacity;
    }
    
    /**
     * Get maximum capacity
     * @return Maximum number of occupants allowed
     */
    public int getMaxCapacity() {
        return maxCapacity;
    }
    
    /**
     * Set water temperature
     * @param temperature Temperature in Celsius
     */
    public void setWaterTemperature(double temperature) {
        if (temperature >= 18.0 && temperature <= 32.0) {
            this.waterTemperature = temperature;
        }
    }
    
    /**
     * Get current water temperature
     * @return Temperature in Celsius
     */
    public double getWaterTemperature() {
        return waterTemperature;
    }
    
    /**
     * Toggle pool cleaning mode - prevents new occupants from entering
     */
    public void toggleCleaningMode() {
        poolCleaningMode = !poolCleaningMode;
    }
    
    /**
     * Check if pool is in cleaning mode
     * @return true if in cleaning mode
     */
    public boolean isInCleaningMode() {
        return poolCleaningMode;
    }
    
    /**
     * Get list of safety equipment
     * @return Array of safety equipment names
     */
    public String[] getSafetyEquipment() {
        return safetyEquipment.clone();
    }
    
    /**
     * Get enhanced status report with swimming area-specific information
     * @return Detailed status report for swimming area
     */
    @Override
    public String getStatusReport() {
        StringBuilder report = new StringBuilder();
        report.append(super.getStatusReport()).append("\n");
        report.append("Capacity: ").append(occupantCount).append("/").append(maxCapacity).append("\n");
        report.append("Water Temperature: ").append(waterTemperature).append("°C\n");
        report.append("Pool Status: ").append(poolCleaningMode ? "CLEANING IN PROGRESS" : "OPEN FOR USE");
        return report.toString();
    }
}