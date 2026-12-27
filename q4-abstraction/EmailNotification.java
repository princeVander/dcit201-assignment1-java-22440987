//Name: Prince Kyei Baffour
//Student ID:22440987
//Question 4


 public class EmailNotification extends Notification implements Schedulable {
        public EmailNotification(String recipient, String message) {
                super(recipient, message);
                    }
                        @Override
                            public String getChannel() {
                                    return "Email";
                                        }
 
 @Override
 public boolean isValidRecipient() {
     if (getRecipient() == null) {
             return false;
                 }
                     int at = getRecipient().indexOf('@');
                         int dot = getRecipient().indexOf('.', at + 1);
                             return at > 0 && dot > at + 1;
                             }
                             @Override
                             public double getCost() {
                                 return 0.0;
                                 }
 
     @Override
         public String schedule(String dateTime) {
                 if (!isValidRecipient()) {
                             return "Cannot schedule Email: invalid recipient";
                                     }
                                             return "Email scheduled to " + getRecipient() + " for " + dateTime;
                                                 }
                                                 }
 