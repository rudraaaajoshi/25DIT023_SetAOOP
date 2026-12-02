package club.app;

import club.model.*;

public class Main {

    public static void main(String[] args) {

        Membership[] arr = new Membership[4];


        arr[0] = new BasicMembership("Asha", 3);
        arr[1] = new BasicMembership("Ravi");
        arr[2] = new PremiumMembership("Meera", 6);
        arr[3] = new PremiumMembership("Karan", 12);

        for (int i = 0; i < 4; i++) {
            System.out.println("Created: " + arr[i].receipt());
        } 

        try {
            BasicMembership b = new BasicMembership("Tina", 0);
        }
        catch (InvalidDurationException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            ((Freezable) arr[2]).freeze(20);
            System.out.println("Meera: frozen 20 day(s)");
        }
        catch (FreezeLimitException e) {
            System.out.println("Meera: " + e.getMessage());
        }

        try {
            ((Freezable) arr[2]).freeze(15);
            System.out.println("Meera: frozen 15 day(s)");
        }
        catch (FreezeLimitException e) {
            System.out.println("Meera: " + e.getMessage());
        }


        try {
            ((Freezable) arr[3]).freeze(30);
            System.out.println("Karan: frozen 30 day(s)");
        }
        catch (FreezeLimitException e) {
            System.out.println("Karan: " + e.getMessage());
        }

        if (arr[0] instanceof Freezable) {
            try {
                ((Freezable) arr[0]).freeze(10);
            }
            catch (FreezeLimitException e) {
                System.out.println("Asha: " + e.getMessage());
            }
        }
        else {
            System.out.println(
                "Asha: freezing not available for " + arr[0].type()
            );
        }

        double total = 0;

        for (int i = 0; i < 4; i++) {
            total = total + arr[i].totalFee();
        }

        System.out.println("Memberships created: " +
                           Membership.getCreated());

        System.out.println("Total fees: Rs. " +
                           String.format("%.2f", total));
    }
}


