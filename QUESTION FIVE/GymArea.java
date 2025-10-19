/**
 * GymArea class for managing the gym facilities at Speke Apartments
 * Extends AccommodationArea with gym-specific functionality
 */
public class GymArea extends AccommodationArea {
    private int maxCapacity;
    private boolean equipmentMaintenanceMode;
    private String[] availableEquipment;
    
    public GymArea() {
        super("Gym Area");
        this.maxCapacity = 50; // Maximum capacity for gym
        this.equipmentMaintenanceMode = false;
        this.availableEquipment = new String[]{
            "Treadmills", "Weight Machines", "Free Weights", 
            "Stationary Bikes", "Rowing Machines"
        };
    }
    
    /**
     * Add occupants with capacity check for gym safety
     * @param count Number of occupants to add
     */
    @Override
    public void addOccupants(int count) {
        if (count > 0 && (occupantCount + count) <= maxCapacity) {
            super.addOccupants(count);
        }
    }
    
    /**
     * Check if gym is at capacity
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
     * Toggle equipment maintenance mode
     */
    public void toggleMaintenanceMode() {
        equipmentMaintenanceMode = !equipmentMaintenanceMode;
    }
    
    /**
     * Check if equipment is in maintenance mode
     * @return true if in maintenance mode
     */
    public boolean isInMaintenanceMode() {
        return equipmentMaintenanceMode;
    }
    
    /**
     * Get list of available equipment
     * @return Array of equipment names
     */
    public String[] getAvailableEquipment() {
        return availableEquipment.clone();
    }
    
    /**
     * Get enhanced status report with gym-specific information
     * @return Detailed status report for gym area
     */
    @Override
    public String getStatusReport() {
        StringBuilder report = new StringBuilder();
        report.append(super.getStatusReport()).append("\n");
        report.append("Capacity: ").append(occupantCount).append("/").append(maxCapacity).append("\n");
        report.append("Equipment Status: ").append(equipmentMaintenanceMode ? "MAINTENANCE MODE" : "OPERATIONAL");
        return report.toString();
    }
}