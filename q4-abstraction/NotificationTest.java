//Name: Prince Kyei Baffour
//Student ID:22440987
//Question 4

public class NotificationTest {
        public static void main(String[] args) {
                NotificationService service = new NotificationService();
                        service.add(new SmsNotification("0241234567", "Welcome to the faculty notice board."));
                                service.add(new EmailNotification("student@university.edu.gh", "Your examination timetable is ready."));
                                        service.add(new PushNotification("tok_1234567890ab", "New grades posted."));
                                            

service.add(new EmailNotification("invalid-email", "This should fail."));
String longSms = "A".repeat(170);
service.add(new SmsNotification("0209876543", longSms));

        double total = service.sendAll();
                System.out.printf("Total cost: GHS %.2f%n", total);
                        service.scheduleAll("2027-05-01 10:00");
                            }

}
                        

