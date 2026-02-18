package de.uniwue.cash;
import java.util.*;

public class CashSumFactory {

    public static CashSum createEmptyCashSum(){
      Map<CashUnit, Integer> units = new HashMap<>();
      return new CashSum(units);
    }

    public static CashSum createCashSumFromUnits(List<CashUnit> units){
        Map<CashUnit, Integer> map = new HashMap<>();
        for(CashUnit unit: units) {
            if(map.containsKey(unit)){
                map.put(unit,map.get(unit)+1);
            }else {
                map.put(unit, 1);
            }
        }
        return new CashSum(map);
    }

    public static Optional<CashUnit> findLargestFittingUnit(int amountInCents, Set<CashUnit> allowed){
        CashUnit max = null;
         for(CashUnit unit: allowed){
             if(unit.valueInCents()<=amountInCents){
                 if(max==null || unit.valueInCents() > max.valueInCents()){
                     max = unit;
                 }
             }
         }
         if(max==null){
             return Optional.empty();
         }
         return Optional.of(max);
    }

    public static Optional<CashSum> createCashSumFromAllowedSet(int amountInCents, Set<CashUnit> allowed){
        Map<CashUnit, Integer> set= new HashMap<>();
        while(amountInCents>0){
            Optional<CashUnit> largest= findLargestFittingUnit(amountInCents,allowed);
            if(largest.isEmpty()){
                break;
            }
            amountInCents-=largest.get().valueInCents();
            if(set.containsKey(largest.get())){
                set.put(largest.get(),set.get(largest.get())+1);
            }else {
                set.put(largest.get(), 1);
            }
            }
        if(amountInCents!=0){
            return Optional.empty();
        }
        return Optional.of(new CashSum(set));
    }

    public static Optional<CashSum> createCashSum(int amountInCents){
        Set<CashUnit> set= new HashSet<>(Arrays.asList(CashUnit.values()));
        if(amountInCents == 0){
            return Optional.of(createEmptyCashSum());
        }
        return createCashSumFromAllowedSet(amountInCents,set);
    }

    public static Optional<CashSum> createOnlyCoinsCashSum(int amountInCents){
        Set<CashUnit> set1= new HashSet<>();
        for(CashUnit unit : CashUnit.values()){
            if(unit.valueInCents()<500){
                set1.add(unit);
            }
        }
        if(amountInCents == 0){
            return Optional.of(createEmptyCashSum());
        }
        return createCashSumFromAllowedSet(amountInCents,set1);
    }

    public static Optional<CashSum> createNoCoinsCashSum(int amountInCents){
        Set<CashUnit> set2= new HashSet<>();
        for(CashUnit unit : CashUnit.values()){
            if(unit.valueInCents()>=500){
                set2.add(unit);
            }
        }
        if(amountInCents == 0){
            return Optional.of(createEmptyCashSum());
        }
        return createCashSumFromAllowedSet(amountInCents,set2);
    }

    public static Optional<CashSum> createOnlyOneUnitCashSum(int amountInCents, CashUnit unit){
        Map<CashUnit, Integer> map = new HashMap<>();
        if (amountInCents == 0) {
            return Optional.of(createEmptyCashSum());
        }
        if (amountInCents % unit.valueInCents() != 0) {
            return Optional.empty();
        }
        map.put(unit, amountInCents / unit.valueInCents());
        return Optional.of(new CashSum(map));
    }

    public static Optional<CashSum> createMaxPartsCashSum(int amountInCents) {
        Map<CashUnit, Integer> map = new HashMap<>();
        if (amountInCents == 0) {
            return Optional.of(createEmptyCashSum());
        }
        CashUnit min = null;
        for (CashUnit unit : CashUnit.values()) {
            if (min == null || unit.valueInCents() < min.valueInCents()) {
                min=unit;
            }
        }
        if (amountInCents % min.valueInCents()!= 0) {
            return Optional.empty();
        }
        map.put(min,amountInCents/min.valueInCents());
        return Optional.of(new CashSum(map));
    }

    public static Optional<CashSum> createFromString(String string) {
        if (string == null || string.isBlank()) {
            return Optional.of(createEmptyCashSum());
        }
        Map<CashUnit, Integer> map = new HashMap<>();
        String[] parts = string.split(", ");
        CashUnit before = null;
        for (String part : parts) {
            String[] teile = part.split(" x ");
            if (teile.length != 2) {
                return Optional.empty();
            }
            int menge;
            try {
                menge = Integer.parseInt(teile[0]);
            } catch (NumberFormatException e) {
                return Optional.empty();
            }
            if (menge <= 0) {
                return Optional.empty();
            }
            CashUnit match = null;
            for (CashUnit unit : CashUnit.values()) {
                if (unit.valueAsString().equals(teile[1])) {
                    match = unit;
                    break;
                }
            }
            if (match == null) {
                return Optional.empty();
            }
            if (map.containsKey(match)) {
                return Optional.empty();
            }
            if (before != null && match.valueInCents() < before.valueInCents()) {
                return Optional.empty();
            }
            before = match;
            map.put(match, menge);
        }
        return Optional.of(new CashSum(map));
    }

    public static Set<CashSum> getAllSubsets(CashSum sum) {
        Set<CashSum> result = new HashSet<>();
        result.add(new CashSum(new HashMap<>()));
        for (CashUnit unit : sum.getUnits()) {
            int maxCount = sum.getAmountOfUnit(unit);
            Set<CashSum> newSubs = new HashSet<>();
            for (CashSum existing : result) {
                for (int i = 1; i <= maxCount; i++) {
                    Map<CashUnit, Integer> map = new HashMap<>(existing.units);
                    map.put(unit, i);
                    newSubs.add(new CashSum(map));
                }
            }
            result.addAll(newSubs);
        }
        return result;
    }

    public static Set<CashSum> allPossibleCombinations(int amountInCents) {
        Set<CashSum> result = new HashSet<>();
        if (amountInCents <= 0) return result;

        List<CashUnit> units = CashUnit.getSortedUnits();
        backtrack(result, new HashMap<>(), units, 0, amountInCents);
        return result;
    }

    private static void backtrack(Set<CashSum> result, Map<CashUnit,Integer> current,
                                  List<CashUnit> units, int index, int remaining) {
        if (remaining == 0) {
            result.add(new CashSum(new HashMap<>(current)));
            return;
        }
        if (index >= units.size() || remaining < 0) return;

        CashUnit u = units.get(index);
        int maxCount = remaining / u.valueInCents();

        for (int count = 0; count <= maxCount; count++) {
            if (count > 0) current.put(u, count);
            else current.remove(u);
            backtrack(result, current, units, index + 1, remaining - count * u.valueInCents());
        }
        current.remove(u);
    }

}
