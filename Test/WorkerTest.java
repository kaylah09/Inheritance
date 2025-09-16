import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;




public class WorkerTest {

    Worker W1, W2;

    @BeforeEach
    void setup() {
        W1 = new Worker("W00001", "Alex", "Rivera", "Mr.", 1999, 20.0);
        W2 = new Worker("W00002", "Bri",  "Nguyen", "Ms.", 2000, 24.50);
    }


    @Test
    void calculateWeeklyPay_40h_NoOverTime ()
    {
        // 40 * 20.0 = 800.0
        assertEquals(800.0, W1.calculateWeeklyPay(40.0), 1e-6);
    }




    @Test
    void calculateWeeklyPay_50_10overTime ()
    {
        // 40*20 + 10*20*1.5 = 800 + 300 = 1100
        assertEquals(1100.0, W1.calculateWeeklyPay(50.0), 1e-6);
    }


    @Test
    void getHourlyPayRate() {
        assertEquals(20.0, W1.getHourlyPayRate(), 1e-6);
    }








    @Test
    void getID()
    {
        assertEquals("W00001", W1.getID());
    }
    @Test
    void getFirstName()
    {
        assertEquals("Alex",W1.getFirstName());
    }

    @Test
    void getLastName ()
    {
        assertEquals("Rivera", W1.getLastName());
    }

    @Test
    void getTitle ()
    {
        assertEquals("Mr.", W1.getTitle());
    }


    @Test
    void getYOB ()
    {
        assertEquals(1999, W1.getYOB());
    }

    @Test
    void GetHourlyPayRate()
    {
        assertEquals(20.0, W1.getHourlyPayRate(), 1e-6);
    }

    @Test
    void equals()
    {
        W1.setFirstName("Alex");
        W1.setLastName("Rivera");
        W1.setYOB(1999);
        W1.setHourlyPayRate(20.0);
        W1.setTitle("Mr.");
        assertEquals(true, W1.equals(W1));
        assertEquals(false,W1.equals(W2));
    }



}
