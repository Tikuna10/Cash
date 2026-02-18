package de.uniwue.cash;
import java.util.*;

public class CashSum {

    protected Map<CashUnit, Integer> units;

    public CashSum(Map<CashUnit, Integer> units) {
        if (units == null) {
            throw new IllegalArgumentException("Map darf nicht null sein");
        }
        this.units = new HashMap<>();
        for (Map.Entry<CashUnit, Integer> entry : units.entrySet()) {
            CashUnit unit = entry.getKey();
            Integer amount = entry.getValue();
            if (unit == null) {
                throw new IllegalArgumentException("Key darf nicht null sein");
            }
            if (amount == null) {
                throw new IllegalArgumentException("Value darf nicht null sein");
            }
            if (amount < 0) {
                throw new IllegalArgumentException("Menge darf nicht negativ sein");
            }
            if (amount > 0) {
                this.units.put(unit, amount);
            }
        }
    }

    public int getAmountOfUnit(CashUnit unit){
        if(units.containsKey(unit)){
            return units.get(unit);
        } else{
            return 0;
        }
    }

    public int getValueInCents(){
        int sum = 0;
        for(CashUnit unit: units.keySet()){
            sum+= getAmountOfUnit(unit)* unit.valueInCents();
        }
        return sum;
    }

    public double getValueInEuros(){
        return getValueInCents() / 100.0;
    }

    public Set<CashUnit> getUnits() {
        Set<CashUnit> menge = new HashSet<>();
        for (CashUnit unit : units.keySet()) {
            if (getAmountOfUnit(unit) > 0) {
                menge.add(unit);
            }
        }
        return menge;
    }
    public List<CashUnit> getFlattenUnits(){
        List<CashUnit> list = new ArrayList<>();
        for(CashUnit unit :units.keySet()) {
            int amount = getAmountOfUnit(unit);
            for(int i=0; i<amount; i++){
                list.add(unit);
            }
        }
        return list;
    }

    public int getNumberOfParts(){
        int n=0;
        for(CashUnit unit:units.keySet()){
            n+=getAmountOfUnit(unit);
            }
        return n;
    }

    public double getAverageAmountOfParts(){
        double unit = getNumberOfParts();
        double n = CashUnit.values().length;
        return unit/n;
    }

    public boolean onlyCoins(){
        for(CashUnit unit: units.keySet()){
            if(!unit.isCoin()){
                return false;
            }
        }
        return true;
    }

    public boolean isSubset(CashSum other){
        for(CashUnit unit: units.keySet()){
          if(getAmountOfUnit(unit)> other.getAmountOfUnit(unit)){
             return false;
          }
        }
        return true;
    }

    @Override
    public String toString() {
        List<String> list = new ArrayList<>();
        String s = "";
        for(CashUnit unit: CashUnit.getSortedUnits()){
            if(getAmountOfUnit(unit)>0){
                list.add(getAmountOfUnit(unit) + " x " + unit.valueAsString());
            }
        }
    return String.join(", ", list);
    }

    public CashSum add(CashUnit unit, int amount){
        if(amount<=0){
            throw new IllegalArgumentException("Negativ");
        }
        Map<CashUnit, Integer> sum = new HashMap<>(this.units); // unit reinkopieren
        int newAmount =0;
        newAmount = amount + getAmountOfUnit(unit);
        sum.put(unit, newAmount);
        return new CashSum(sum);
    }

    public CashSum add(CashUnit unit) {
        return add(unit, 1);
    }

    public CashSum add(CashSum other){
        Map<CashUnit, Integer> combine = new HashMap<>(this.units);
        for(CashUnit unit: CashUnit.values()){
          int n = this.getAmountOfUnit(unit)+  other.getAmountOfUnit(unit);
          combine.put(unit,n);
        }
        return new CashSum(combine);
    }

    public Optional<CashSum> subtract(CashUnit unit) {
        Map<CashUnit, Integer> sub = new HashMap<>(this.units);
        if (getAmountOfUnit(unit) <= 0) {
            return Optional.empty();
        }
        int newAmount = getAmountOfUnit(unit) - 1;
        if (newAmount > 0) {
            sub.put(unit, newAmount);
        } else {
            sub.remove(unit);
        }
        return Optional.of(new CashSum(sub));
    }

    public Optional<CashSum> subtract(CashUnit unit, int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Neg Wert");
        }
        if (getAmountOfUnit(unit) < amount) {
            return Optional.empty();
        }
        Map<CashUnit, Integer> sub = new HashMap<>(this.units);
        int newAmount = getAmountOfUnit(unit) - amount;
        if (newAmount > 0) {
            sub.put(unit, newAmount);
        } else {
            sub.remove(unit);
        }
        return Optional.of(new CashSum(sub));
    }

    public Optional<CashSum> subtract(CashSum other) {
        Map<CashUnit, Integer> sub = new HashMap<>(this.units);
        for (CashUnit unit : CashUnit.values()) {
            int newAmount = getAmountOfUnit(unit) - other.getAmountOfUnit(unit);
            if (newAmount < 0) {
                return Optional.empty();
            }
            if (newAmount > 0) {
                sub.put(unit, newAmount);
            } else {
                sub.remove(unit);
            }
        }
        return Optional.of(new CashSum(sub));
    }

    @Override
    public boolean equals(Object o) {
        CashSum other = (CashSum) o;
        for(CashUnit unit: CashUnit.values()){
            if(this.getAmountOfUnit(unit) != other.getAmountOfUnit(unit)){
                return false;
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(units);
    }
}
