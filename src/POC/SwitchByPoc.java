
package POC;

import java.util.Scanner;

public class SwitchByPoc {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String yn, nyn, cyn;

        double price = 0;
        double nprice = 0;

        do {

            System.out.println("ENTER CATEGORY OF AN ITEM");
            System.out.println("veg OR nonveg");

            String Category = sc.next();

            switch (Category) {

            case "veg" -> {

                do {

                    System.out.println("ENTER ANY ITEM BASED ON VEG");
                    String nameveg = sc.next();

                    switch (nameveg) {

                    case "pb" -> {
                        System.out.println("PB MEANS PANEER BIRYANI");
                        int pbp = 600;
                        price = price + pbp;
                        System.out.println("THE PRICE OF PANEER BIRYANI PRICE IS " + pbp);
                    }

                    case "cb" -> {
                        System.out.println("CB MEANS CASHEW BIRYANI");
                        int cbp = 700;
                        price = price + cbp;
                        System.out.println("THE PRICE OF CASHEW BIRYANI PRICE IS " + cbp);
                    }

                    case "mb" -> {
                        System.out.println("MB MEANS MUSHROOM BIRYANI");
                        int mbp = 900;
                        price = price + mbp;
                        System.out.println("THE PRICE OF MUSHROOM BIRYANI PRICE IS " + mbp);
                    }

                    default ->
                        System.out.println("INVALID ITEM IN THIS RESTAURANT");

                    }

                    System.out.println("DO YOU WANT TO CONTINUE THIS CATEGORY YES OR NO");
                    yn = sc.next();

                } while (yn.equalsIgnoreCase("yes"));

                System.out.println("THE TOTAL BILL OF VEG ITEMS IS " + price);

            }

            case "nonveg" -> {

                do {

                    System.out.println("ENTER ANY ITEM BASED ON NON VEG");
                    String nveg = sc.next();

                    switch (nveg) {

                    case "chb" -> {
                        System.out.println("ENTER CHICKEN BIRYANI ITEM");
                        int chbp = 600;
                        nprice = nprice + chbp;
                        System.out.println("THE PRICE OF CHICKEN BIRYANI IS " + chbp);
                    }

                    case "fb" -> {
                        System.out.println("THE FISH BIRYANI ITEM");
                        int fbp = 900;
                        nprice = nprice + fbp;
                        System.out.println("THE PRICE OF FISH BIRYANI IS " + fbp);
                    }

                    case "pb" -> {
                        System.out.println("ENTER PRAWNS BIRYANI ITEM");
                        int pbp = 890;
                        nprice = nprice + pbp;
                        System.out.println("THE PRICE OF PRAWNS BIRYANI IS " + pbp);
                    }

                    default ->
                        System.out.println("INVALID NON VEG ITEM");

                    }

                    System.out.println("DO YOU WANT TO CONTINUE THIS CATEGORY YES OR NO");
                    nyn = sc.next();

                } while (nyn.equalsIgnoreCase("yes"));

                System.out.println("THE TOTAL BILL OF NON VEG ITEMS IS " + nprice);

            }

            default ->
                System.out.println("INVALID CATEGORY");

            }

            System.out.println("DO YOU WANT TO CONTINUE WITH ANOTHER CATEGORY? YES OR NO");
            cyn = sc.next();

        } while (cyn.equalsIgnoreCase("yes"));

        System.out.println("THE TOTAL VEG BILL IS " + price);
        System.out.println("THE TOTAL NON VEG BILL IS " + nprice);
        System.out.println("THE TOTAL BILL OF NON VEG AND VEG IS " + (nprice + price));

        sc.close();
    }
}
