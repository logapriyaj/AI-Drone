import java.util.Scanner;

class AIDroneAgent {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== AI DRONE AGENT SYSTEM ===");

        System.out.print("Enter obstacle distance in meters: ");
        int distance = sc.nextInt();     // Sensor input (Sense)

        // THINK (Decision Making by AI Agent)
        if (distance > 5) {
            System.out.println("Decision: Path is clear.");
            moveForward();
        } 
        else if (distance > 2 && distance <= 5) {
            System.out.println("Decision: Obstacle near.");
            slowDown();
        } 
        else {
            System.out.println("Decision: Obstacle very close!");
            avoidObstacle();
        }

        sc.close();
    }

    // ACT (Drone actions)
    static void moveForward() {
        System.out.println("Action: Drone is flying forward.");
    }

    static void slowDown() {
        System.out.println("Action: Drone is slowing down.");
    }

    static void avoidObstacle() {
        System.out.println("Action: Drone is turning right to avoid obstacle.");
    }
}

