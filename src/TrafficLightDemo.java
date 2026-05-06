enum TrafficLightColor {
    RED, YELLOW, GREEN
}

class TrafficLightSimulator {
    private TrafficLightColor currentLight;

    TrafficLightSimulator(TrafficLightColor color) {
        this.currentLight = color;
    }

    public void changeColor() {
        switch (currentLight) {
            case RED:
                currentLight = TrafficLightColor.GREEN;
                break;
            case YELLOW:
                currentLight = TrafficLightColor.RED;
                break;
            case GREEN:
                currentLight = TrafficLightColor.YELLOW;
                break;
        }
    }

    @Override
    public String toString() {
        return "The traffic light is: " + currentLight;
    }
}

public class TrafficLightDemo {
    public static void main(String[] args) {
        TrafficLightSimulator sim = new TrafficLightSimulator(TrafficLightColor.RED);


        while (true) {
            System.out.println(sim.toString());
            sim.changeColor();


            try {
                Thread.sleep(1000); // Wait for 1 second
            } catch (InterruptedException e) {
                System.out.println("Simulation interrupted");
                break;
            }
        }
    }
}