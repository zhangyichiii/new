package loop;

public class WhleText3 {
    public static void main(String[] args){
        calc();
    }

    public static int calc(){
        double money = 100000;
        int year = 0;
        while(money<200000){
            money = money * 1.017;
            year++;
        }
        System.out.println(year);

        return year;
    }
}
