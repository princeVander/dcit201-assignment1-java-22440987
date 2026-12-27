//Name: Prince Kyei Baffour
//Student ID:22440987
//Question 3

public class HourlyEmployee extends Employee {

private double hourlyRate;
protected double hoursWorked;

 public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
super(name, staffId, 0);
this.hourlyRate = hourlyRate;
 this.hoursWorked = hoursWorked;
     }

  @Override
 public double calculatePay() {
  if (hoursWorked <= 160) {
  return hoursWorked * hourlyRate;
      }
  return 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
      }
  @Override
 public String getRole() {
return "Hourly";
  }
  public double getHoursworked(){
    return hoursWorked;
  }

  public double getHoursWorked() {
        return hoursWorked;
        }
  }
   
