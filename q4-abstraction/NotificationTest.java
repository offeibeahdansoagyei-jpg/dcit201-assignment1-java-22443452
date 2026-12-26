// Name: Agnes Offeibeah Danso-Agyei | Student ID: 22443452 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures start on Monday."));
        service.add(new SmsNotification("0209876543",
                "Reminder: registration closes on Friday. ".repeat(5)));
        service.add(new EmailNotification("student@st.ug.edu.gh",
                "Your exam timetable has been published on the portal."));
        service.add(new EmailNotification("student.ug.edu.gh", "This address has no @ sign."));
        service.add(new PushNotification("tok_a1b2c3d4e5", "New grade posted."));

        double total = service.sendAll();
        System.out.printf("Total cost: GHS %.2f%n", total);
        service.scheduleAll("2027-01-15 08:00");
    }
}
