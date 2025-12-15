import java.util.ArrayList;
import java.util.Scanner;

class Hood {
    String name;
    ArrayList<String> rules = new ArrayList<>();
    ArrayList<String> members = new ArrayList<>();

    Hood(String name) {
        this.name = name;
    }

    void addRule(String rule) {
        rules.add(rule);
    }

    void joinHood(String memberName) {
        if(!members.contains(memberName)) {
            members.add(memberName);
            System.out.println(memberName + " joined " + name + "!");
        } else {
            System.out.println(memberName + " is already in " + name);
        }
    }

    void showHood() {
        System.out.println("\n=== " + name + " ===");
        System.out.println("Rules:");
        for(int i = 0; i < rules.size(); i++) {
            System.out.println((i+1) + ". " + rules.get(i));
        }
        System.out.println("Members:");
        for(String m : members) {
            System.out.println("- " + m);
        }
    }
}

public class HoodArmy {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sample hoods
        Hood brothersHood = new Hood("Brothers' Hood");
        brothersHood.addRule("Respect every member");
        brothersHood.addRule("Have each other’s back");
        brothersHood.addRule("Show up on time");
        brothersHood.addRule("Keep secrets in the circle");
        brothersHood.addRule("Celebrate wins together");

        Hood sistersPact = new Hood("Sisters' Pact");
        sistersPact.addRule("Support each other daily");
        sistersPact.addRule("Share knowledge openly");
        sistersPact.addRule("Communicate honestly");
        sistersPact.addRule("Help members in need");
        sistersPact.addRule("Lift each other up always");

        ArrayList<Hood> hoods = new ArrayList<>();
        hoods.add(brothersHood);
        hoods.add(sistersPact);

        System.out.println("Welcome to HoodArmy!");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Show available hoods
        System.out.println("\nAvailable Hoods:");
        for(int i = 0; i < hoods.size(); i++) {
            System.out.println((i+1) + ". " + hoods.get(i).name);
        }

        System.out.print("\nWhich hood do you want to join? (1-" + hoods.size() + "): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if(choice >= 1 && choice <= hoods.size()) {
            Hood selectedHood = hoods.get(choice - 1);
            selectedHood.joinHood(name);
            selectedHood.showHood();
        } else {
            System.out.println("Invalid choice!");
        }

        scanner.close();
    }
}
