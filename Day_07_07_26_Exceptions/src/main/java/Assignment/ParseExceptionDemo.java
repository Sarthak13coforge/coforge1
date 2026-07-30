package Assignment;

import java.text.ParseException;
import java.text.SimpleDateFormat;

// Ye exception tab aata hai jab date ya kisi format ko parse karte time input format galat ho.

public class ParseExceptionDemo {

    public static void main(String[] args) throws ParseException {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

      //  sdf.parse("02/04/2003");
      //  sdf.parse("2026-07-08"); // date is not in format

        System.out.println("Date Parsed");
    }
}