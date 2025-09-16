import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SalaryWorkerTest {

    SalaryWorker S1, S2, S3, S4, S5;
@BeforeEach
void setup() {
    S1 = new SalaryWorker("S00001", "Jason", "Tester1", "Mr.", 1996, 55000 );
    S2 = new SalaryWorker("S00002", "Sam", "Tester2", "Mr.", 1990, 65000 );
    S3 = new SalaryWorker("S00003", "Amy", "Tester3", "Mrs.", 1976, 85000 );
    S4 = new SalaryWorker("S00004", "Adam", "Tester4", "Mr.", 1997, 95000 );
    S5 = new SalaryWorker("S00005", "Kim", "Test5", "Ms.", 2001, 75000 );
}
@Test
void weeklyPay_AnnualDividedBy52_IgnoreHours()
{
    double expected = 55000.0 / 52.0;
    assertEquals(expected, S1.calculateWeeklyPay(0.0),   1e-6);
    assertEquals(expected, S1.calculateWeeklyPay(40.0),  1e-6);
    assertEquals(expected, S1.calculateWeeklyPay(100.0), 1e-6);
}



@Test
void getID()
{
    assertEquals("S00001", S1.getID());
}
@Test
void getFirstName()
    {
assertEquals("Jason",S1.getFirstName());
    }

@Test
void getLastName ()
{
    assertEquals("Tester1", S1.getLastName());
}

@Test
    void getTitle ()
    {
        assertEquals("Mr.", S1.getTitle());
    }


    @Test
    void getYOB ()
    {
        assertEquals(1996, S1.getYOB());
    }

    @Test
    void getAnnualSalary()
    {
        assertEquals(55000, S1.getAnnualSalary(), 1e-6);
    }



@Test
    void equals()
{
    S1.setFirstName("Jason");
    S1.setLastName("Tester1");
    S1.setYOB(1996);
    S1.setAnnualSalary(55000);
    S1.setTitle("Mr.");
assertEquals(true, S1.equals(S1));
assertEquals(false,S1.equals(S2));
}

}
