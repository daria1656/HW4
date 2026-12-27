package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public class Bomber extends myAbstractBattleship {
    private static final int BASE_MAINTENANCE_COST = 5000;
    private static final int DISCOUNT_DENOMINATOR = 10;

    private final int numberOfTechnicians;

    public Bomber(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
        this.numberOfTechnicians = numberOfTechnicians;
    }

    public int getNumberOfTechnicians() {
        return numberOfTechnicians;
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return BASE_MAINTENANCE_COST + getWeaponsMaintenanceCost() * (DISCOUNT_DENOMINATOR - numberOfTechnicians) / DISCOUNT_DENOMINATOR;
    }
	@Override
    public String toString() {
        return super.toString() + "\n\tNumberOfTechnicians=" + numberOfTechnicians;
    }
}
