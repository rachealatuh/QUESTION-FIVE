/**
 * Abstract base class for accommodation areas in Speke Apartments
 * Provides common functionality for occupant management and lighting control
 */
public abstract class AccommodationArea {
    protected String areaName;
    protected int occupantCount;
    protected boolean[] lights; // Array for 3 lights (index 0-2 for lights 1-3)
    
    public AccommodationArea(String areaName) {
        this.areaName = areaName;
        this.occupantCount = 0;
        this.lights = new boolean[3]; // All lights start OFF
    }
    
    /**
     * Add occupants to the area
     * @param count Number of occupants to add
     */
    public void addOccupants(int count) {
        if (count > 0) {
            occupantCount += count;
        }
    }
    
    /**
     * Remove occupants from the area
     * @param count Number of occupants to remove
     * @return true if operation successful, false if would go below zero
     */
    public boolean removeOccupants(int count) {
        if (count > 0 && occupantCount >= count) {
            occupantCount -= count;
            return true;
        }
        return false;
    }
    
    /**
     * Turn on a specific light
     * @param lightNumber Light number (1-3)
     * @return true if operation successful, false if invalid light number
     */
    public boolean turnOnLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
            return true;
        }
        return false;
    }
    
    /**
     * Turn off a specific light
     * @param lightNumber Light number (1-3)
     * @return true if operation successful, false if invalid light number
     */
    public boolean turnOffLight(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
            return true;
        }
        return false;
    }
    
    /**
     * Get current occupant count
     * @return Number of current occupants
     */
    public int getOccupantCount() {
        return occupantCount;
    }
    
    /**
     * Get area name
     * @return Name of the area
     */
    public String getAreaName() {
        return areaName;
    }
    
    /**
     * Get status of all lights
     * @return Array of light states (true = ON, false = OFF)
     */
    public boolean[] getLightStates() {
        return lights.clone();
    }
    
    /**
     * Get formatted status report
     * @return String containing area name, occupant count, and light states
     */
    public String getStatusReport() {
        StringBuilder report = new StringBuilder();
        report.append("Area: ").append(areaName).append("\n");
        report.append("Occupants: ").append(occupantCount).append("\n");
        report.append("Lights: ");
        for (int i = 0; i < lights.length; i++) {
            report.append("Light ").append(i + 1).append(": ");
            report.append(lights[i] ? "ON" : "OFF");
            if (i < lights.length - 1) {
                report.append(", ");
            }
        }
        return report.toString();
    }
}