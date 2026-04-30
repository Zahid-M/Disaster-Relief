import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
//Zahid Mannan
//2/25/2026
//P2 - Disaster Relief
//TA: Kuhu
//CSE 123
public class Testing {

    @Test
    @DisplayName("STUDENT TEST - Case #1")
    public void firstTestCase() 
    {
        List<Region> sites = new ArrayList<>();
        sites.add(new Region("Region1", 60, 500));
        sites.add(new Region("Region2", 70, 700));
        sites.add(new Region("Region3", 80, 200));
        Allocation test = Client.allocateRelief(2000, sites);
        assertEquals(210, test.totalPeople());
        assertEquals(1400, test.totalCost());
        assertEquals(3, test.size());

    }

    @Test
    @DisplayName("STUDENT TEST - Case #2")
    public void secondTestCase()
    {
        List<Region> sites = new ArrayList<>();
        sites.add(new Region("Region1", 60, 500));
        sites.add(new Region("Region2", 70, 700));
        sites.add(new Region("Region3", 80, 200));
        Allocation test = Client.allocateRelief(100, sites);
        assertEquals(0, test.totalPeople());
        assertEquals(0, test.totalCost());
        assertEquals(0, test.size());
    }

    @Test
    @DisplayName("STUDENT TEST - Case #3")
    public void thirdTestCase() 
    {
        List<Region> sites = new ArrayList<>();
        sites.add(new Region("Region1", 60, 500));
        sites.add(new Region("Region2", 70, 700));
        sites.add(new Region("Region3", 80, 600));
        sites.add(new Region("Region4", 90, 500));
        Allocation test = Client.allocateRelief(1150, sites);
        assertEquals(170, test.totalPeople());
        assertEquals(1100, test.totalCost());
        assertEquals(2, test.size());
    }
}
