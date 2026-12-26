// Name: Ernestina Opoku 
// Student ID: 22483309
// Question 4: Abstraction Test

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your exam timetable is ready."));
        service.add(new SmsNotification("0559876543",
                "Dear student, please note that the resit examination for DCIT 201 will take place on Monday at 9am in the main hall. Bring your student ID card. Good luck."));
        service.add(new EmailNotification("student@ug.edu.gh", "Results are out on the portal."));
        service.add(new PushNotification("tok_1234567890", "New notice posted."));

        service.add(new SmsNotification("12345", "Bad SMS recipient."));
        service.add(new EmailNotification("not-an-email", "Bad email recipient."));
        service.add(new PushNotification("invalidtoken", "Bad push token."));

        System.out.println("=== Sending all ===");
        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\n=== Scheduling all valid Schedulable notifications ===");
        service.scheduleAll("2026-10-15 09:00");
    }
}
