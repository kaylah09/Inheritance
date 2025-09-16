

public class Worker extends Person {
    // ===== FIELD (a.k.a. INSTANCE VARIABLE) =====
    // Each Worker object has its own hourlyPayRate value.

    private double hourlyPayRate;


    // ===== CONSTRUCTOR =====
    // A constructor builds a new Worker object.
    // The parameters (ID, FirstName, ...) are the info we pass in to set it up.
    public Worker (String ID, String FirstName, String LastName, String Title, int YOB,double rate)
         {
             super (ID, FirstName,LastName,Title,YOB);
        setHourlyPayRate (rate);
         }


    public double getHourlyPayRate()
    {
        return hourlyPayRate;
    }


    public void setHourlyPayRate(double rate)
    {
        if (rate < 0) throw new IllegalArgumentException("Hourly Pay Rate must be >= 0 ");
        this.hourlyPayRate = rate;
    }



    // ===== METHOD that RETURNS a value =====
    // Purpose: compute how much to pay for a given number of hours.
    // Return type is double -> caller gets a number back.
    public double calculateWeeklyPay (double hoursWorked )
    {
        if (hoursWorked < 0) throw new IllegalArgumentException("hoursWorked must be >= 0");
        double regular = Math.min(40.0,hoursWorked);
        double overtime = Math.max (0.0, hoursWorked - 40);
        return (regular * hourlyPayRate) + (overtime * hourlyPayRate * 1.5);
    }


    // ===== METHOD that DOES NOT return a value (void) =====
    // Purpose: display/print a breakdown for the user.
    // Since we are only printing (adverse effect) and not handing back a number, it's void.

       public void displayWeeklyPay (double hoursWorked)
    {    if (hoursWorked < 0) throw new IllegalArgumentException("hoursWorked must be >= 0");

        double regular = Math.min(40.0, hoursWorked);
        double overtime = Math.max(0.0, hoursWorked - 40);

        double regularPay = regular * hourlyPayRate;
        double overtimePay =  overtime * hourlyPayRate * 1.5 ;
        double totalPay = regularPay + overtimePay;

        String name = getFirstName() + " " + getLastName();

        System.out.printf("%-20s | %7.1f | %,10.2f | %7.1f | %,10.2f | %,11.2f%n",
                name, regular, regularPay, overtime, overtimePay, totalPay);

    }
    @Override
    public String toCSV()
    {
        return super.toCSV() + ", " + hourlyPayRate;
    }

    @Override
public String toJSON()
{
    String base = super.toJSON().trim();
    int i = base.lastIndexOf('}');
    return base.substring(0, i) + ",\"hourlyPayRate\":" + hourlyPayRate + "}";
}






    @Override
    public String toXML() {
        // if Person.toXML() returns <Person>...</Person>, inject our tag before </Person>
        String base = super.toXML();
        return base.replace("</Person>",
                "<hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate></Person>");
    }
}
