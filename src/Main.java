public class Main {
    void main() {
        //opg1
        //shoppingDiscount();

        //opg2
        //BMIcalculator();

        //opg3
        //TimeOfDayGreeting();

        //opg4
        //studentReport();

        //opg5
        //ShippingEligibility();

        //opg6
        //MovieRatingSystem();

        //opg7
        //RestaurantSeating();

        //opg10
        //RestaurantMenu();

        //opg11
        ShippingCostCalculator();

    }


    public void shoppingDiscount() {
        double totalPrice = 1200;
        double finalPrice = (totalPrice * 0.80);

        if (totalPrice > 1000) {
            System.out.println("Discount given: " + finalPrice + "kr");
        } else {
            System.out.println("Discount not given..");
        }
    }


    public void BMIcalculator() {
        double weight = 65;
        double height = 1.65;
        double bmi = weight / (height * height);
        if (bmi >= 25) {
            System.out.println("Overweight..");
        } else {
            System.out.println("bmi calc done");
        }

    }

    public void TimeOfDayGreeting() {
        int time = 14;

        if (time >= 5 && time <= 11) {
            System.out.println("Good morning!!");
        } else if (time >= 12 && time <= 17) {
            System.out.println("Good afternoon!!");
        } else if (time >= 18 && time <= 21) {
            System.out.println("Good evening!!");
        } else {
            System.out.println("Good night!!");
        }

    }

    public void studentReport() {
        int score = 88;
        char grade = 'A';
        boolean passed = true;

        System.out.println("=== STUDENT REPORT ===");
        System.out.println("Score: " + score + "\nGrade: " + grade + "\nPassed? " + passed);

        if (grade == 'A') {
            System.out.println("Comment: Excellent!!");
        } else if (grade == 'B') {
            System.out.println("Comment: Good!");
        } else if (grade == 'C') {
            System.out.println("Comment: Satisfactory.");
        } else if (grade == 'D') {
            System.out.println("Comment: Needs improvement.");
        } else {
            System.out.println("Comment: Failing.");
        }


    }

    public void ShippingEligibility() {
        double totalPrice = 350;
        boolean isMember = true;
        double shippingCost;

        if (totalPrice > 500 || (isMember && totalPrice > 200)) {
            shippingCost = 0.0;
            System.out.println("Free shipping!!!");
        } else {
            shippingCost = 50.0;
        }

        double finalTotal = totalPrice + shippingCost;
        System.out.println("Total: " + finalTotal + "kr");
    }


    public void MovieRatingSystem() {
        int ageLimit = 15;
        int guestAge = 14;
        boolean hasParentalConsent = true;

        if (guestAge >= ageLimit || guestAge >= 13 && hasParentalConsent) {
            System.out.println("Can watch movie!!");
        } else {
            System.out.println("Can't watch movie..");
        }

    }

    public void RestaurantSeating() {
        int partySize = 4;
        int availableSeats = 6;
        boolean hasReservation = false;
        int waitTime = 20;
        boolean restaurantFull = false;

        if (partySize <= availableSeats &&
                hasReservation || waitTime < 25 && !restaurantFull) {
            System.out.println("Table available\n" + "Waiting time: " + waitTime);
        } else {
            System.out.println("No table available");
        }

    }


    public void RestaurantMenu() {
        String item = "pizza";
        int quantity = 2;
        double price;

        switch (item) {
            case "burger":
                price = 89.0;
                break;
            case "pizza":
                price = 95.0;
                break;
            case "salad":
                price = 65.0;
                break;
            case "pasta":
                price = 79.0;
                break;
            case "steak":
                price = 145.0;
                break;
            default:
                price = 0;
        }

        double total = price * quantity;

        System.out.println("Item: " + item +
                "\nPrice pr. item: " + price + " kr" +
                "\nQuantity: " + quantity + "\nTotal: " + total + " kr");

    }

    public void ShippingCostCalculator() {
        String zone = "National";
        double weight = 7.0;
        double price;
        double extraPrice = 0;

        switch (zone) {
            case "Local":
                price = 50.0;
                break;
            case "Regional":
                price = 100.0;
                break;
            case "National":
                price = 150.0;
                break;
            case "International":
                price = 300.0;
                break;
            default:
                price = 0;
        }

        if (weight > 5.0) {
            double extraKg = weight - 5.0;
            extraPrice = extraKg * 20.0;
        }

        double totalCost = price + extraPrice;

        System.out.println("Zone: " + zone + "\nWeight: " + weight + " kg" +
                "\nBase cost: " + price + " kr" +
                "\nExtra weight cost: " + extraPrice + " kr"
                + "\nTotal: " + totalCost + " kr");

    }






}












