import java.util.ArrayList;
import java.util.List;

public class InheritanceDemo {
    public static void main(String[] args) {

        List<Worker> staff = new ArrayList<>();

        staff.add(new Worker("W00001", "Kaylah", "Hammond", "Ms.", 2003, 23.50));
        staff.add(new Worker("W00002", "Amber", "Smith", "Mrs.", 2000, 25.75));
        staff.add(new Worker("W00003", "Josh", "Adams", "Mr.", 1991, 20.50));

        staff.add(new SalaryWorker("S00001", "Jamie", "Coleman", "Mrs.", 1989, 65000));
        staff.add(new SalaryWorker("S00002", "Aaron", "Knowles", "Mr.", 1999, 55000));
        staff.add(new SalaryWorker("S00003", "Ashley", "Turner", "Mrs.", 2001, 75000));

        double[] weeks = {40.0, 50.0, 40.0};

        for (int w = 0; w < weeks.length; w++) {
            double hours = weeks[w];
            System.out.printf("%n========== WEEK %d (%.1f hours) ==========%n", (w + 1), hours);

            // Header (labels) — print each week before the rows
            System.out.printf("%-20s | %7s | %10s | %7s | %10s | %11s%n",
                    "Name", "Reg(h)", "Reg($)", "OT(h)", "OT($)", "Total($)");
            System.out.println("--------------------+---------+------------+---------+------------+-----------");

            // Rows
            for (Worker worker : staff) {
                worker.displayWeeklyPay(hours);  // polymorphic: Worker vs SalaryWorker
            }
        }
    }

    }
