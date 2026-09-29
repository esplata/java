import java.util.Date;
import java.util.Calendar;


class CreateDates {
    public static void main (String args[]){
        Date d1, d2;
        d1 = new Date();
        System.out.println("Date 1: " + d1);

        Calendar c2 = Calendar.getInstance();
        c2.set(1971,7,1);
        d2 = c2.getTime();
        //new Calendar(71,7,1,7,30);
        System.out.println("Date 2: " + d2);

        Calendar d3 = Calendar.getInstance();
        //d3.set("April 3 1993 3:24 PM");
        System.out.println("Date 3: " + d3);
    }
}
