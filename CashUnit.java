package de.uniwue.cash;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Collections;
import java.util.List;
import java.util.Set;

public enum CashUnit { FIVE_CENT, TEN_CENT, TWENTY_CENT, FIFTY_CENT, ONE_EURO, TWO_EURO,
    FIVE_EURO, TEN_EURO, TWENTY_EURO;

    public int valueInCents(){
        int cent = 0;
        switch(this){
            case FIVE_CENT: cent = 5; break;
            case TEN_CENT: cent= 10; break;
            case TWENTY_CENT: cent = 20; break;
            case FIFTY_CENT: cent = 50; break;
            case ONE_EURO: cent = 100; break;
            case TWO_EURO: cent= 200; break;
            case FIVE_EURO: cent = 500; break;
            case TEN_EURO: cent = 1000; break;
            case TWENTY_EURO: cent = 2000; break;
            default:
        }
        return cent;
    }

    public double valueInEuros(){
        return valueInCents() / 100.0;
    }

    public boolean isCoin(){
        if(this.valueInCents()<=200){
            return true;
        }
        return false;
    }

    public boolean isEuro(){
        if (this.valueInCents()>=100){
            return true;
        }
        return false;
    }

    public String valueAsString(){
        String v = "";
        if(isEuro()){
            v= (int)valueInEuros() + "€";
        } else if (isCoin()){
            v= valueInCents() + "ct";
        }
        return v;
    }

    public static Comparator<CashUnit> getCashUnitComparator(){
        return new Comparator<CashUnit>() {
            @Override
            public int compare(CashUnit u1, CashUnit u2) {
                int a = u1.valueInCents();
                int b = u2.valueInCents();
                if(a<b) {
                    return -1;
                } else if (a>b){
                    return 1;
                }
                return 0;
            }
        };
    }

    public static List<CashUnit> getSortedUnits(){
        List<CashUnit> list = new ArrayList<>();
        for (CashUnit c:CashUnit.values()){
            list.add(c);
        }
        Collections.sort(list, getCashUnitComparator());
        return list;
    }

    public static List<CashUnit> getSortedUnitsReversed(){
        List<CashUnit> list= getSortedUnits();
        List<CashUnit> list2 = new ArrayList<>();
        for(int i= list.size()-1; i>=0; i--){
             list2.add(list.get(i));
        }
        return list2;
    }
}
