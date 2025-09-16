public class SalaryWorker extends Worker{
    private double annualSalary;



    public SalaryWorker(String ID, String FirstName, String LastName, String Title, int YOB, double annualSalary)
    {
        super(ID, FirstName, LastName, Title, YOB, 0.0);
        setAnnualSalary (annualSalary);
    }

    public double getAnnualSalary()  {return annualSalary;}


    public void setAnnualSalary(double annualSalary) {
        if (annualSalary < 0) {
            throw new IllegalArgumentException("annualSalary must be >= 0");
        }
        this.annualSalary = annualSalary;
    }

    @Override
    public double calculateWeeklyPay (double hoursWorked)
    {  if (hoursWorked < 0) {
        throw new IllegalArgumentException("hoursWorked must be >= 0");
    }
        return  annualSalary / 52.0;
    }


    @Override
    public void displayWeeklyPay (double hoursWorked)
    { if (hoursWorked < 0) throw new IllegalArgumentException("hoursWorked must be >= 0");
        double weekly = calculateWeeklyPay(hoursWorked);
        String name = getFirstName() + " " + getLastName();
        System.out.printf("%-20s | %7.1f | %10.2f | %7.1f | %10.2f | %11.2f%n",
                name, hoursWorked, weekly, 0.0, 0.0, weekly);
        System.out.println();
        System.out.printf("  (Weekly pay = annualSalary/52 = %,.2f)%n",
                weekly);
        System.out.println();
    }

    @Override

    public String toCSV ()
    {
        return super.toCSV() + ", " + annualSalary;

    }

    @Override

    public String toJSON ()
    {
        String base = super.toJSON().trim();
        int i = base.lastIndexOf('}');
        return base.substring(0, i) + ",\"annualSalary\":" + annualSalary + "}";

    }

    @Override
    public String toXML() {
        String base = super.toXML();
        return base.replace("</Person>",
                "<annualSalary>" + annualSalary + "</annualSalary></Person>");
    }
}
