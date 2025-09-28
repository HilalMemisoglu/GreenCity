import java.util.*;

class Device {
    String name;
    int cost;
    int energySaving;
    double sustainabilityScore;
    double efficiency;

    public Device(String name, int cost, int energySaving, double sustainabilityScore) {
        this.name = name;
        this.cost = cost;
        this.energySaving = energySaving;
        this.sustainabilityScore = sustainabilityScore;
        this.efficiency = (energySaving * sustainabilityScore) / cost;
    }
}

public class GreenCityProject {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user for budget
        System.out.print("Please enter your available budget (TRY): ");
        int budget = scanner.nextInt();

        // List of devices
        List<Device> devices = new ArrayList<>(Arrays.asList(
                new Device("Nest Learning Thermostat", 2500, 450, 4.5),
                new Device("Sweechy Power Point", 300, 125, 4.0),
                new Device("Smart Power Strip", 350, 50, 4.0),
                new Device("Eco-Friendly LED Indoor Lighting", 300, 100, 5.0),
                new Device("Innoo Tech Solar LED String Lights", 400, 175, 5.0),
                new Device("Outdoor Solar Garden Lights", 500, 150, 5.0),
                new Device("Low-Flow Showerhead", 400, 50, 5.0),
                new Device("Water Watcher Tracker", 300, 60, 4.0),
                new Device("Greywater Recycling System", 20000, 300, 5.0),
                new Device("Awair Smart Air Purifier", 1500, 75, 4.0),
                new Device("Energy-Efficient Refrigerator", 10000, 300, 4.5),
                new Device("Eco-Friendly Dishwasher", 9000, 250, 4.5),
                new Device("Induction Cooktop", 8000, 200, 4.0),
                new Device("Eco-Friendly Electric Kettle", 1200, 120, 4.5),
                new Device("High-Efficiency Washing Machine", 6000, 150, 4.5),
                new Device("Water-Efficient Washing Machine", 7000, 175, 5.0),
                new Device("Heat Pump Dryer", 10000, 250, 4.0),
                new Device("Bamboo Wireless Charging Table", 2000, 10, 5.0),
                new Device("Eco Ink Cartridge Set", 400, 20, 4.0),
                new Device("Solar Panel Charger (Mobile Devices)", 500, 30, 5.0)));

        // Sort devices by efficiency
        devices.sort((a, b) -> Double.compare(b.efficiency, a.efficiency));

        List<Device> selected = new ArrayList<>();
        int totalCost = 0;
        int totalEnergy = 0;
        double totalImpact = 0;

        // Greedy selection loop
        for (int i = 0; i < devices.size(); i++) {
            Device d = devices.get(i);
            if (totalCost + d.cost <= budget) {
                selected.add(d);
                totalCost += d.cost;
                totalEnergy += d.energySaving;
                totalImpact += d.energySaving * d.sustainabilityScore;
            }
        }

        // Output results
        System.out.println("\n- Selected Devices -");
        for (int i = 0; i < selected.size(); i++) {
            Device d = selected.get(i);
            System.out.printf("- %s | Cost: %d TRY | Energy Saving: %d kWh | Sustainability Score: %.1f\n",
                    d.name, d.cost, d.energySaving, d.sustainabilityScore);
        }

        System.out.println("\n- Summary -");
        System.out.println("Total Cost: " + totalCost + " TRY");
        System.out.println("Total Energy Saved: " + totalEnergy + " kWh");
        System.out.printf("Total Environmental Impact (E × S): %.1f\n", totalImpact);
    }
}