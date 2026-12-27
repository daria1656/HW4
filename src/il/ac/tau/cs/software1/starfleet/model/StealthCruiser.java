package il.ac.tau.cs.software1.starfleet.model;

import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class StealthCruiser extends Fighter {
    private static final int CLOAKING_DEVICE_COST = 50;
    private static final String STANDARD_WEAPON_NAME = "Laser Cannons";
    private static final int STANDARD_WEAPON_FIRE_POWER = 10;
    private static final int STANDARD_WEAPON_COST = 100;

    private static int stealthCruisersCount = 0;

    public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
        stealthCruisersCount++;
    }

    public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
        this(name, commissionYear, maximalSpeed, crewMembers, Arrays.asList(new Weapon(STANDARD_WEAPON_NAME, STANDARD_WEAPON_FIRE_POWER, STANDARD_WEAPON_COST)));
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return super.getAnnualMaintenanceCost() + CLOAKING_DEVICE_COST * stealthCruisersCount;
    }
}