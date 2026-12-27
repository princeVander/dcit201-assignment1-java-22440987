//Name: Prince Kyei Baffour
//Student ID:22440987
//Question 4

 public class SmsNotification extends Notification implements Schedulable {
        public SmsNotification(String recipient, String message) {
                super(recipient, message);
                    }
                        @Override
                            public String getChannel() {
                                    return "SMS";
                                        }
 @Override
 public boolean isValidRecipient() {
     return getRecipient() != null && getRecipient().matches("0\\d{9}");
     }
     @Override
     public double getCost() {
         int segments = (getMessage().length() + 159) / 160;
             return segments * 0.05;
             }
 
     @Override
         public String schedule(String dateTime) {
                 if (!isValidRecipient()) {
     return "Cannot schedule SMS: invalid recipient";
                 }
    return "SMS scheduled to " + getRecipient() + " for " + dateTime;
               }
            }
                                                 

 