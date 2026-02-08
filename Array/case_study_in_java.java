import java.util.Scanner;

public class BirthdayGuests {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ask how many guests are coming
        System.out.print("Enter number of guests: ");
        int n = sc.nextInt();

        // Counters
        int children = 0, adults = 0, seniors = 0;

        // Take ages for all guests
        for (int i = 1; i <= n; i++) {
            System.out.print("Enter age of guest " + i + ": ");
            int age = sc.nextInt();

            if (age < 13) {
                children++;
                System.out.println("Guest " + i + " is a Child.");
            } else if (age < 60) {
                adults++;
                System.out.println("Guest " + i + " is an Adult.");
            } else {
                seniors++;
                System.out.println("Guest " + i + " is an Older Person.");
            }
        }

        // Print summary
        System.out.println("\nSummary of Guests:");
        System.out.println("Children: " + children);
        System.out.println("Adults: " + adults);
        System.out.println("Older People: " + seniors);

        sc.close();
    }
}
