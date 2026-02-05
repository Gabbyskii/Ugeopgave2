public class Main {
    void main(){
        //opg1
        //shoppingDiscount();

        //opg2
        //BMIcalculator();

        //opg3
        //TimeOfDayGreeting();

        //opg4
       //studentReport();

        //opg5
        ShippingEligibility();




    }


    public void  shoppingDiscount(){
        double totalPrice = 1200;
        double finalPrice = (totalPrice * 0.80);

        if (totalPrice > 1000){
            System.out.println("Discount given: " + finalPrice+ "kr");
        } else {
        System.out.println("Discount not given..");
        }
    }


    public void BMIcalculator(){
        double weight = 65;
        double height = 1.65;
        double bmi = weight / (height * height);
        if (bmi >= 25){
            System.out.println("Overweight..");
        } else {
            System.out.println("bmi calc done");
        }

    }

    public void TimeOfDayGreeting(){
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

    public void studentReport(){
        int score = 88;
        char grade = 'A';
        boolean passed = true;

        System.out.println("=== STUDENT REPORT ===");
        System.out.println("Score: "+score+"\nGrade: "+grade+"\nPassed? "+passed);

        if (grade == 'A'){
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

    public void ShippingEligibility(){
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









}
