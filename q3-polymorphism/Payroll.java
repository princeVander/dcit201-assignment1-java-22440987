//Name: Prince Kyei Baffour
//Student ID: 22440987
//Question 3

 public class Payroll {
 public static double totalPayroll(Employee[] staff) {
 double total = 0.0;
 for (Employee e : staff) {
 total += e.calculatePay();
      }
  return total;
     }
                                                        
  public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10.0);
        }
        public static double calculateBonus(Employee e, double percent) {
            return e.calculatePay() * (percent / 100.0);
            }
            

     public static String describe(Employee e) {
     if (e instanceof HourlyEmployee hourly) {
     return hourly.getName() + " worked " + hourly.getHoursWorked() + " hours.";
     } else if (e instanceof CommissionEmployee commission) {
    return commission.getName() + " sold GHS " + String.format("%.2f", commission.getSalesTotal()) + ".";
     } else {
     return e.getName() + " is on a fixed amount.";
     }
       }
           }
                    
        
                     
 
