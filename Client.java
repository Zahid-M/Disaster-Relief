import java.util.*;
//Zahid Mannan
//2/25/2026
//P2 - Disaster Relief
//TA: Kuhu
//CSE 123

// A client class for creating scenarios (list of regions) and allocating relief to said regions.
public class Client {
    private static final Random RAND = new Random();

    public static void main(String[] args) throws Exception {
        // List<Region> scenario = createRandomScenario(10, 10, 100, 1000, 100000);
        List<Region> scenario = createSimpleScenario();
        System.out.println(scenario);
        
        double budget = 2000;
        Allocation allocation = allocateRelief(budget, scenario);
        printResult(allocation, budget);
    }

    //Behavior:
    //Calculates and returns an Allocation of whatever regions fit within the budget and help the
    //most people. If there are multiple allocations with the same number of people, prioritizes the
    //lowest costing one.
    //Exceptions:
    //IllegalArgumentException - thrown when the parameter(sites) is null
    //Returns:
    //Allocation containing the regions which are to be funded. Empty allocation returned if no
    //no sites are to be funded.
    //Paramters:
    //budget - the maximum cost allowed for a region
    //sites - the list of sites which are being considered for relief funding
    public static Allocation allocateRelief(double budget, List<Region> sites) 
    {
        if(sites == null)
        {
            throw new IllegalArgumentException("Null Paramter");
        }
        return allocateHelper(budget, sites, 0, new Allocation());
    }

    //Behavior:
    //Explores all possible allocation of regions from the given index. Returns the allocation that 
    //prioritizes the maximum number of people saved while being within the budget. If numerous
    //allocations save the same number of people, chooses the allocation with the lowest cost.
    //Exceptions:
    //None
    //Returns:
    ///Allocation containing the regions which are to be funded. Empty allocation returned if no
    //no sites are to be funded.
    //Paramters:
    //budget - the maximum cost allowed for a region
    //sites - the list of sites which are being considered for relief funding
    //index - the position in the site list
    //currentAllocation - the allocation of the regions so far
    private static Allocation allocateHelper(double budget, List<Region> sites, int index, 
        Allocation currentAllocation)
    {
        if(currentAllocation.totalCost() > budget)
        {
            return new Allocation();
        }
        else if (index == sites.size())
        {
            return currentAllocation;
        }
        else
        {
            Region currentRegion = sites.get(index);
            Allocation skipFunding = allocateHelper(budget, sites, index + 1, currentAllocation);
            Allocation useFunding = new Allocation();
            if(currentAllocation.totalCost() + currentRegion.getCost() <= budget)
            {
                useFunding = allocateHelper(budget, sites, index + 1, 
                    currentAllocation.withRegion(currentRegion));
            }
            return compareAllocation(skipFunding, useFunding);
        }
    }

    //Behavior:
    //Compares two allocations to dertimine which allocation helps the most amount of people.
    //If they are both tied, chooses the one with the lower cost.
    //Exceptions:
    //None
    //Returns:
    //Allocation containing the maximum number of people helped. If both allocations help the
    //same number of people, returns the lowest costing one.
    //Paramters:
    //allocation1 - the first allocation being compared
    //allocation2 - the second allocation to be compared
    private static Allocation compareAllocation(Allocation allocation1, Allocation allocation2)
    {
        if(allocation1.totalPeople() > allocation2.totalPeople())
        {
            return allocation1;
        }
        else if(allocation2.totalPeople() > allocation1.totalPeople())
        {
            return allocation2;
        }
        
        if(allocation1.totalCost() <= allocation2.totalCost())
        {
            return allocation1;
        }
        else
        {
            return allocation2;
        }

    }

    ///////////////////////////////////////////////////////////////////////////
    // PROVIDED HELPER METHODS - **DO NOT MODIFY ANYTHING BELOW THIS LINE!** //
    ///////////////////////////////////////////////////////////////////////////
    
    /**
    * Prints each allocation in the provided set. Useful for getting a quick overview
    * of all allocations currently in the system.
    * @param allocations Set of allocations to print
    */
    public static void printAllocations(Set<Allocation> allocations) {
        System.out.println("All Allocations:");
        for (Allocation a : allocations) {
            System.out.println("  " + a);
        }
    }

    /**
    * Prints details about a specific allocation result, including the total people
    * helped, total cost, and any leftover budget. Handy for checking if we're
    * within budget limits!
    * @param alloc The allocation to print
    * @param budget The budget to compare against
    */
    public static void printResult(Allocation alloc, double budget) {
        System.out.println("Result: ");
        System.out.println("  " + alloc);
        System.out.println("  People helped: " + alloc.totalPeople());
        System.out.printf("  Cost: $%.2f\n", alloc.totalCost());
        System.out.printf("  Unused budget: $%.2f\n", (budget - alloc.totalCost()));
    }

    /**
    * Creates a scenario with numRegions regions by randomly choosing the population 
    * and cost of each region.
    * @param numRegions Number of regions to create
    * @param minPop Minimum population per region
    * @param maxPop Maximum population per region
    * @param minCostPer Minimum cost per person
    * @param maxCostPer Maximum cost per person
    * @return A list of randomly generated regions
    */
    public static List<Region> createRandomScenario(int numRegions, int minPop, int maxPop,
                                                    double minCostPer, double maxCostPer) {
        List<Region> result = new ArrayList<>();

        for (int i = 0; i < numRegions; i++) {
            int pop = RAND.nextInt(maxPop - minPop + 1) + minPop;
            double cost = (RAND.nextDouble(maxCostPer - minCostPer) + minCostPer) * pop;
            result.add(new Region("Region #" + i, pop, round2(cost)));
        }

        return result;
    }

    /**
    * Manually creates a simple list of regions to represent a known scenario.
    * @return A simple list of regions
    */
    public static List<Region> createSimpleScenario() {
        List<Region> result = new ArrayList<>();

        result.add(new Region("Region #1", 50, 500));
        result.add(new Region("Region #2", 100, 700));
        result.add(new Region("Region #3", 60, 1000));
        result.add(new Region("Region #4", 20, 1000));
        result.add(new Region("Region #5", 200, 900));

        return result;
    }    

    /**
    * Rounds a number to two decimal places.
    * @param num The number to round
    * @return The number rounded to two decimal places
    */
    private static double round2(double num) {
        return Math.round(num * 100) / 100.0;
    }
}
