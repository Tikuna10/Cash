package de.uniwue.cash;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.List;
import java.util.Arrays;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        for (CashUnit unit : CashUnit.values()) {
            if (unit.valueInCents() < 100) {
                System.out.println(unit + ": " + unit.valueInCents() + " ct ");
            } else{
                System.out.println(unit + ": " + unit.valueInEuros() + " € ");
            }
        }
        System.out.println("\nSorted Units:");
        System.out.println(CashUnit.getSortedUnits());

        System.out.println("\nSorted Units Reversed:");
        System.out.println(CashUnit.getSortedUnitsReversed());

        System.out.println("\nCashSum");
        Map<CashUnit, Integer> units = new HashMap<>();
        units.put(CashUnit.TWENTY_EURO, 5);
        units.put(CashUnit.TWO_EURO, 2);
        units.put(CashUnit.TWENTY_CENT, 4);

        CashSum sum = new CashSum(units);
        System.out.println("Sum: " + sum);
        System.out.println("In cents: " + sum.getValueInCents());
        System.out.println("In euros: " + sum.getValueInEuros());
        System.out.println("Units: " + sum.getUnits());
        System.out.println("Flatten: " + sum.getFlattenUnits());
        System.out.println("Number of parts: " + sum.getNumberOfParts());
        System.out.println("Average amount of parts: " + sum.getAverageAmountOfParts());
        System.out.println("Only coins? " + sum.onlyCoins());

        CashSum sum2 = sum.add(CashUnit.TWENTY_EURO,2);
        System.out.println("Plus 2 TWENTY_EURO: " + sum2);

        System.out.println("Sum2 - 2x1€: " + sum2.subtract(CashUnit.TWO_EURO, 1)
                .orElse(new CashSum(new HashMap<>())));

        CashSum sum3 = new CashSum(Map.of(CashUnit.TWENTY_EURO, 1,  CashUnit.ONE_EURO, 1));
        System.out.println("Sum2 - Sum3: " + sum2.subtract(sum3).orElse(new CashSum(new HashMap<>())));

        System.out.println("\nisSubset Tests");
        CashSum sum4 = new CashSum(Map.of(CashUnit.TEN_EURO, 1, CashUnit.ONE_EURO, 2));

        System.out.println("Sum4: " + sum4);
        System.out.println("Sum4 is subset of Sum2? " + sum4.isSubset(sum2));

        CashSum sum5 = sum.add(CashUnit.FIVE_EURO);
        System.out.println("\nSum2 == Sum5? " + sum2.equals(sum5));

        System.out.println("\nCashSumFactory");

        CashSum empty = CashSumFactory.createEmptyCashSum();
        System.out.println("Empty CashSum: " + empty);

        List<CashUnit> units1 = Arrays.asList(CashUnit.ONE_EURO, CashUnit.ONE_EURO, CashUnit.TEN_EURO,CashUnit.TWENTY_EURO,CashUnit.TWO_EURO);
        CashSum fromUnits = CashSumFactory.createCashSumFromUnits(units1);
        System.out.println("From Units: " + fromUnits);

        Set<CashUnit> allowed = new HashSet<>(Arrays.asList(CashUnit.FIVE_EURO, CashUnit.ONE_EURO, CashUnit.TWENTY_CENT,  CashUnit.TWO_EURO));
        Optional<CashUnit> largest = CashSumFactory.findLargestFittingUnit(500, allowed);
        System.out.println("Largest fitting unit for 5€: " + largest.orElse(null));

        Optional<CashSum> allowedSum = CashSumFactory.createCashSumFromAllowedSet(1000, allowed);
        System.out.println("CashSum from allowed set 10€: " + allowedSum.orElse(new CashSum(new HashMap<>())));

        Optional<CashSum> cashSum = CashSumFactory.createCashSum(1580);
        System.out.println("Create CashSum 15,80€: " + cashSum.orElse(new CashSum(new HashMap<>())));

        Optional<CashSum> coinsOnly = CashSumFactory.createOnlyCoinsCashSum(480);
        System.out.println("Only coins 4,80€: " + coinsOnly.orElse(new CashSum(new HashMap<>())));

        Optional<CashSum> noCoins = CashSumFactory.createNoCoinsCashSum(1500);
        System.out.println("No coins 15€: " + noCoins.orElse(new CashSum(new HashMap<>())));

        Optional<CashSum> oneUnit = CashSumFactory.createOnlyOneUnitCashSum(1000, CashUnit.TEN_EURO);
        System.out.println("Only TEN_EURO 10€: " + oneUnit.orElse(new CashSum(new HashMap<>())));

        Optional<CashSum> maxParts = CashSumFactory.createMaxPartsCashSum(400);
        System.out.println("Max parts 4€: " + maxParts.orElse(new CashSum(new HashMap<>())));

        String str = "2 x 10€, 3 x 1€, 5 x 20ct";
        Optional<CashSum> fromString = CashSumFactory.createFromString(str);
        System.out.println("From string '" + str + "': " + fromString.orElse(new CashSum(new HashMap<>())));
    }
}
