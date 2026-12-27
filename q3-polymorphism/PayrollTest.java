//Name: Prince Kyei Baffour
//Student ID:22440987
//Question3

  public class PayrollTest {
public static void main(String[] args) {
 Employee[] staff = new Employee[] {
new Employee("Ama Mensah", "E001", 4500.00),
new HourlyEmployee("Kofi Boateng", "E002", 25.00, 180.00),
 new CommissionEmployee("Yaw Owusu", "E003", 2000.00, 50000.00, 0.05),
new Intern("Akosua Darko", "E004")
     };

     for (Employee e : staff) {
            System.out.println(e);
            }
            System.out.printf("Total payroll: GHS %.2f%n", Payroll.totalPayroll(staff));
     

     System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
             staff[0].getName(), Payroll.calculateBonus(staff[0]));
             System.out.printf("Bonus (15%%) for %s: GHS %.2f%n",
                     staff[0].getName(), Payroll.calculateBonus(staff[0], 15.0));

    for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
                              }
                     }}
                                        
                                        
              

  