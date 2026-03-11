import java.util.*;

// Donor class
class Donor {
    String name;
    String bloodGroup;
    String city;
    String contact;
    int daysSinceLastDonation;

    Donor(String name, String bloodGroup, String city, String contact, int days) {
        this.name = name;
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.contact = contact;
        this.daysSinceLastDonation = days;
    }
}

public class BloodFinderSystem {

    static ArrayList<Donor> donors = new ArrayList<>();
    static Queue<String> requestQueue = new LinkedList<>();
    static Stack<String> requestHistory = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    static HashMap<String, ArrayList<Donor>> bloodIndex = new HashMap<>();
        
    static void loadDonors() {

        donors.add(new Donor("Sri", "B+", "Hyderabad", "8074125575", 120));
        donors.add(new Donor("Anjali", "O+", "Chennai", "9123456780", 95));
        donors.add(new Donor("Ravi", "A+", "Hyderabad", "9001234567", 150));
        donors.add(new Donor("Harshini", "B+", "Hyderabad", "9959240702", 110));
        donors.add(new Donor("Kiran", "O+", "Bangalore", "9012345678", 80));

        // HASH TABLE STORAGE 
        for (Donor d : donors) {
            bloodIndex.putIfAbsent(d.bloodGroup, new ArrayList<>());
            bloodIndex.get(d.bloodGroup).add(d);
        }
       
    }

    
    static void viewDonors() {

        System.out.println("\nAvailable Donors\n");

        for (Donor d : donors) {
            System.out.println(
                    d.name + " | " + d.bloodGroup + " | " + d.city +
                    " | " + d.contact + " | Days since donation: " +
                    d.daysSinceLastDonation);
        }
    }

    // Search donor
    static void searchDonor() {

        System.out.print("Enter Blood Group: ");
        String blood = sc.next();

        System.out.print("Enter City: ");
        String city = sc.next();

        boolean found = false;

        System.out.println("\nMatching Donors:\n");

        for (Donor d : donors) {

            if (d.bloodGroup.equalsIgnoreCase(blood)
                    && d.city.equalsIgnoreCase(city)
                    && d.daysSinceLastDonation >= 90) {

                System.out.println(
                        "Name: " + d.name +
                        " | Contact: " + d.contact +
                        " | City: " + d.city);

                found = true;
            }
        }

        if (!found)
            System.out.println("No eligible donors found.");
    }

    // Add emergency request
    static void addRequest() {

        System.out.print("Enter Blood Group Needed: ");
        String blood = sc.next();

        System.out.print("Enter City: ");
        String city = sc.next();

        String request = blood + " needed in " + city;

        requestQueue.add(request);
        requestHistory.push(request);

        System.out.println("Emergency request added!");
    }

    // Process request
    static void processRequest() {

        if (requestQueue.isEmpty()) {
            System.out.println("No pending requests.");
            return;
        }

        String req = requestQueue.poll();

        System.out.println("Processing request: " + req);

        String blood = req.split(" ")[0];
        String city = req.split(" ")[3];

        for (Donor d : donors) {

            if (d.bloodGroup.equalsIgnoreCase(blood)
                    && d.city.equalsIgnoreCase(city)
                    && d.daysSinceLastDonation >= 90) {

                System.out.println("\nDonor Found!");
                System.out.println("Name: " + d.name);
                System.out.println("Contact: " + d.contact);
                System.out.println("City: " + d.city);
                return;
            }
        }

        System.out.println("No donors available currently.");
    }

    // Sort donors by eligibility
    static void sortDonors() {

        donors.sort((a, b) -> b.daysSinceLastDonation - a.daysSinceLastDonation);

        System.out.println("Donors sorted by eligibility.");
    }

    // View request history
    static void viewHistory() {

        if (requestHistory.isEmpty()) {
            System.out.println("No request history.");
            return;
        }

        System.out.println("\nRequest History\n");

        for (String r : requestHistory)
            System.out.println(r);
    }

    public static void main(String[] args) {

        loadDonors();

        while (true) {

            System.out.println("\n===== Emergency Blood Finder =====");

            System.out.println("1. View Donors");
            System.out.println("2. Search Donor");
            System.out.println("3. Add Emergency Request");
            System.out.println("4. Process Request");
            System.out.println("5. Sort Donors");
            System.out.println("6. View Request History");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewDonors();
                    break;

                case 2:
                    searchDonor();
                    break;

                case 3:
                    addRequest();
                    break;

                case 4:
                    processRequest();
                    break;

                case 5:
                    sortDonors();
                    break;

                case 6:
                    viewHistory();
                    break;

                case 7:
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}