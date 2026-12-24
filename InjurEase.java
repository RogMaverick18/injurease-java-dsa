import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class Node {
    String data;
    Node next;

    Node(String data) {
        this.data = data;
        this.next = null;
    }
}

class Player {
    String id;
    String name;
    String injuryType;
    String injurySeverity;
    String recoveryTime;

    Player(String id, String name, String injuryType, String injurySeverity, String recoveryTime) {
        this.id = id;
        this.name = name;
        this.injuryType = injuryType;
        this.injurySeverity = injurySeverity;
        this.recoveryTime = recoveryTime;
    }

    @Override
    public String toString() {
        System.out.println("| ID | Name | Injury Type | Injury Severity | Recovery Time |"); 
        return " | " + id + " | " + name + " | " + injuryType + " | " + injurySeverity + " | " + recoveryTime + " | ";
    }
}

public class InjurEase {
    private Node head;
    private HashMap<String, Player> playerMap;

    public InjurEase() {
        this.head = null;
        playerMap = new HashMap<>();
        load("players.csv");
    }

    private void load(String fileName) {
        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] details = line.split(",");
                if (details.length == 5) {
                    Player player = new Player(details[0], details[1], details[2], details[3], details[4]);
                    playerMap.put(details[0], player);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void read() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter player IDs (type 'done' to finish):");

        while (true) {
            String input = sc.nextLine();
            if (input.equals("done")) {
                break;
            }
            if (playerMap.containsKey(input)) {
                ListAdd(input);
            } else {
                System.out.println("Player ID not found in database.");
            }
        }
    }

    private void ListAdd(String data) {
        Node newNode = new Node(data);
        if (head == null || head.data.compareTo(data) >= 0) {
            newNode.next = head;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.data.compareTo(data) < 0) {
                current = current.next;
            }
            newNode.next = current.next;
            current.next = newNode;
        }
    }

    public void disp() {
        Node current = head;
        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public void add() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter player ID's for the corresponding user names:");

        Node current = head;
        while (current != null) {
            System.out.print(current.data + ": ");
            String playerId = sc.nextLine();
            if (playerMap.containsKey(playerId)) {
                current.data = playerId;
            } else {
                System.out.println("Player ID not found.");
            }
            current = current.next;
        }
    }

    private void register(String playerId) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter player name: ");
        String name = sc.nextLine();
        System.out.print("Enter injury type: ");
        String injuryType = sc.nextLine();
        System.out.print("Enter injury severity: ");
        String injurySeverity = sc.nextLine();
        System.out.print("Enter recovery time: ");
        String recoveryTime = sc.nextLine();

        Player newPlayer = new Player(playerId, name, injuryType, injurySeverity, recoveryTime);
        playerMap.put(playerId, newPlayer);

        try (FileWriter fw = new FileWriter("players.csv", true)) {
            fw.write(String.format("%s,%s,%s,%s,%s\n", playerId, name, injuryType, injurySeverity, recoveryTime));
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("Player registered successfully.");
    }

    public void dispDet(String playerId) {
        Player player = playerMap.get(playerId);
        if (player != null) {
            System.out.println(player);
        } else {
            System.out.println("Player details not found.");
        }
    }

    public void dispAll() {
        TreeMap<String, Player> sortedMap = new TreeMap<>(playerMap);
        for (Map.Entry<String, Player> entry : sortedMap.entrySet()) {
            System.out.println(entry.getValue());
            System.out.println();
        }
    }

    public void ManagerH() {
        Scanner sc = new Scanner(System.in);
        String input;
        do {
            System.out.println("Enter player ID to display details:");
            input = sc.nextLine();
            dispDet(input);
            System.out.println("Do you want to see more records? (yes/no)");
        } while (sc.nextLine().equalsIgnoreCase("yes"));
    }

    public void PhysioH() {
        Scanner sc = new Scanner(System.in);
        String input;
        do {
            System.out.println("1. View\n2. Register\nEnter your choice:");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.println("Enter player ID to display details:");
                    input = sc.nextLine();
                    dispDet(input);
                    break;
                case 2:
                    System.out.println("Enter new player ID to register:");
                    input = sc.nextLine();
                    register(input);
                    break;
                default:
                    System.out.println("Invalid choice.");
                    break;
            }

            System.out.println("Do you want to view or register more records? (yes/no)");
        } while (sc.nextLine().equalsIgnoreCase("yes"));
    }

    public static void main(String[] args) {
        InjurEase ob = new InjurEase();
        if (args.length > 0) {
            switch (args[0]) {
                case "1":
                    ob.ManagerH();
                    break;
                case "2":
                    ob.PhysioH();
                    break;
                default:
                    System.out.println("Invalid argument");
                    break;
            }
        } else {
            System.exit(0);
        }
    }
}
