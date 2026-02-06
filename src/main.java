void main(){

 //Opgave 1.
 //En butik giver 20% discount hvis totalPrice > 1000 kr.
/*
 double finalPrice;
 double totalPrice = 1500.0;

    if (totalPrice > 1000) {
        finalPrice = totalPrice * 0.8;
        System.out.println("Discount eligible!");
    }

    System.out.println("Final price: " + finalPrice + " kr");

 */

    //Opgave 2

    //Scenario: BMI = weight / (height * height). BMI >= 25 er overweight.
    //
    //Opgave: Beregn BMI og print status.

    double height = 1.79;
    double weight = 60.0;
    double bmi = weight / (height * height);

    System.out.println("BMI is: " + bmi);

    if (bmi>=25){
        System.out.println("Overvægtig");
    } else if (bmi>=18.5){
        System.out.println("Normalvægtig");
    }else{
        System.out.println("Undervægtig");
    }

    //Opgave 3

    //Scenario: Afhængig af hvad tid på dagen det er, skal der printes en passende besked.
    // Hvis klokken er mellem 5-11 er det formiddag, eftermiddag (12-17), aften (18-21), nat (22-4).
    //
    //Opgave: Klokken er 14.


    int time = 14;
    if (time>=5 && time<=11){
        System.out.println("Goodmorning!");
    }else if (time>=12 && time<=17){
        System.out.println("Good afternoon!");
    }else if (time>=18 && time<=21){
        System.out.println("Good evening!");
    }else{
        System.out.println("Goodnight!");
    }


    //Opgave 4

    //Scenario: Lav en komplet student rapport med score, grade, status, og comment.
    //
    //Score = 88
    //Print grade (A/B/C/D/F)
    //Print status (PASS/FAIL)
    //Print comment baseret på grade:
    // A="Excellent", B="Good", C="Satisfactory", D="Needs improvement", F="Failing"

   int score = 88;
    String grade;
    String status;
    String comment;

    if (score>= 90){
        grade = "A";
        comment= "Perfect job!";
    }else if(score>=80){
        grade = "B";
        comment= "Good job!";
    }else if(score>=70){
        grade = "C";
        comment = "Good enough";
    }else if(score>=60){
        grade = "D";
        comment = "Needs work";
    }else{
        grade = "F";
        comment = "Failing";
    }

    if (score>=60){
        status = "Passed";
    }else{
        status = "Failed";
    }

    System.out.println("====REPORT CARD===");
    System.out.println("Score: "+score);
    System.out.println("Grade: "+grade);
    System.out.println("Status: "+status);
    System.out.println("Comment: "+comment);



    //Opgave 5

    //Scenario: Free shipping hvis:
    // (totalPrice > 500) OR (isMember AND totalPrice > 200).
    // Beregn shipping cost (0 hvis free, ellers 50 kr).
    //
    //Test med totalPrice = 350, isMember = true.


    double totalPrice = 350.0;
    boolean isMember = true;
    double shippingCost;

    if (totalPrice>500 || isMember && totalPrice > 200){
        shippingCost = 0;
        System.out.println("Free shipping!");
    }else{
        shippingCost = 50;
    }
    double finalTotal = totalPrice + shippingCost;
    System.out.println("Subtotal: " + totalPrice + " kr");
    System.out.println("Shipping: " + shippingCost + " kr");
    System.out.println("Total: " + finalTotal + " kr");


    //opgave 6

    //Scenario: En biograf tjekker om gæster må se en film.
    // Filmen har en aldersgrænse. Gæsten må se filmen hvis de er gamle nok, ELLER hvis de er mindst 13 og har forældretilladelse.
    //
    //Opgave: Skriv kode der tjekker om gæsten må se filmen.
    // Test med ageLimit = 15, guestAge = 14, hasParentalConsent = true.

    int ageLimit = 15;
    int guestAge = 14;
    boolean hasParentalConsent = true;

    if (guestAge>=ageLimit || guestAge>=13 && hasParentalConsent){
        System.out.println("Can watch movie!");
    }else{
        System.out.println("too young to watch movie!");
    }


    //Opgave 7

    //Scenario: En restaurant tjekker om en gruppe kan få bord.
    // De skal have plads nok, og enten have reservation eller kort ventetid.
    // Restauranten må heller ikke være fyldt.
    //
    //Opgave: Skriv kode der tjekker om gruppen kan få bord.
    // Test med partySize = 4, availableSeats = 6, hasReservation = false, waitTime = 20,
    // restaurantFull = false.

    int partySize = 4;
    int availableSeats = 6;
    boolean hasReservation = false;
    int waitTime = 20;
    boolean restaurantFull = false;

    if (partySize<availableSeats && hasReservation || waitTime<30){
        System.out.println("Table available");
        System.out.println("Estimated wait: "+ waitTime + " minutes");
    }else {
        System.out.println("No available table");
    }

    //Opgave 8

   //Scenario: Et forsikringsselskab beregner præmie baseret på risiko.
    // Højere præmie gives hvis kunden er ung (under 25) eller ældre (over 70),
    // har haft mere end 2 ulykker, eller bor i en risikozone.

   // Opgave: Skriv kode der beregner præmien.
    // Basispræmie er 5000 kr, tillæg for høj risiko er 2000 kr.
    // Test med age = 22, hasAccidents = false, accidents = 0, riskZone = false.

    int age = 22;
    boolean hasAccidents = false;
    int accidents = 0;
    boolean riskZone = false;
    int basicPremium = 5000;
    int highRisk = 2000;

    if (age<25 || age>70 || accidents>2 || riskZone){

    }



    //Opgave 15

   // Scenario: Du sparer 500 kr om måneden. Hvor mange måneder før du har 10,000 kr?

        //    Opgave: Simulate saving med while loop.

    double monthlyDeposit = 500.0;
    double goalSaved = 10000.0;
    double saved = 0;
    int months = 0;

    while (saved< goalSaved){
        saved += monthlyDeposit;
        months++;
    }
    System.out.println("Month " + months + ": " + saved + " kr");

//Opgave 16

    //Scenario: Du låner 5000 kr.
    // Du betaler 200 kr om måneden. Hvor mange måneder, før du har betalt lånet tilbage?

           // Opgave: Simulate loan repayment.

    double loan = 5000.0;
    double monthlyPayback = 200.0;
    double paidBack = 0.0;
    int month = 0;

    while (paidBack<loan){
        paidBack+=monthlyPayback;
        month++;
    }
    System.out.println("Month " + month + ": " + loan + " kr left");

    System.out.println("Loan paid off in " + month + " months");


    //opgave 17

   // Skriv et program der printer en tabel over temperaturomregninger fra Celsius til Fahrenheit.

         //   Krav:

   // Print omregninger fra 0°C til 100°C
    //Gå op i spring af 10 grader (0, 10, 20, ... 100)
  //  Brug formlen: F = C × 9/5 + 32
   // pro tip: Husk at bruge 9.0 og 5.0 i formlen for at få et decimaltal som resultat.


    double celsius = 0.0;

    while (celsius<= 100){
        double fahrenheit = celsius * 9.0/5.0 + 32;
        System.out.println("C: "+celsius+ " ="+ " F: "+ fahrenheit);
        celsius+= 10;
    }


    //opgave 18

    double principal = 10000.0;
    int years = 0;

    while (principal<20000){
        principal *= 1.05;
        years++;
    }
    System.out.println("Target reached in "+years+ " years");


    //opgave 19
/*
    Scanner scan = new Scanner(System.in);
    String correctPassword = "secret123";
    int passwordAttemp = 0;
    boolean correct = false;
    int maxAttempt = 3;

    while (passwordAttemp<maxAttempt && !correct){
        System.out.println("Type password: ");
        String name = scan.nextLine();
        passwordAttemp++;
        if (name.equals(correctPassword)){
            correct = true;
            System.out.println("Acces granted");
        }else{
            System.out.println("Wrong password");
        }
    }if (!correct){
        System.out.println("Account locked");
    }

    /*System.out.println("Type your password: ");
    int input = scan.nextInt();
    System.out.println("User age: " + input);


    scan.nextLine(); // springer til næste linje

    System.out.println("Type your name:");
    String name = scan.nextLine();
    System.out.println("User name: "+ name);

     */



    //opgave 20


        double monthlySaving = 1000.0;
        double total = 0.0;

        for (int month1 = 1; month1 <= 12; month1++){
           total += monthlySaving;
            System.out.println("Month "+ month1 + "="+ total + "Kr.");
        }

        System.out.println(total);

        //opgave 21

        //Scenario: Print gangetabeller for alle tal fra 1 til 10.
    //
    //Opgave: For hvert tal, print n×1 til n×10.

        int n = 8;
        for (int i = 1; i<=10; i++){
            System.out.println(n + "x"+ i +"="+ (n*i));
        }

        //opgave 22

    //Scenario: Classic FizzBuzz problem.
    //
    //Opgave: Print tal 1-30, men:
    //
    //Hvis delelig med 3: print "Fizz"
    //Hvis delelig med 5: print "Buzz"
    //Hvis delelig med begge: print "FizzBuzz"
    //Ellers: print tallet


        for (int l = 1; l<= 30; l++){
            if (l % 3 == 0 && l % 5 == 0){
                System.out.println("FizzBuzz");
            }else if (l % 3 ==0){
                System.out.println("fizz");
            }else if (l % 5 == 0){
                System.out.println("Buzz");
            }else{
                System.out.println(l);
            }
            }

        //opgave 23

   // Scenario: Find om et tal er primtal.

    //Opgave: Check om 29 er et primtal ved at teste om det er deleligt med noget fra 2 til 28.


        int primtal = 29;
        boolean isPrime= true;

        for (int p = 2; p < primtal; p++){
            if (primtal % p == 0){
                isPrime = false;
                break;
            }
        }
        if (isPrime){
            System.out.println(primtal + " is prime");
        } else{
            System.out.println(primtal + " is not prime");
        }


        //opgave 24
    //Scenario: En klasse har scores: {85, 92, 78, 88, 95, 73, 90}.
    //
    //Opgave: Calculate:
    //
    //Average
    //Højeste karakter
    //Laveste karakter
    //Antal over 80

    int [] numbers = {85, 92, 78, 88, 95, 73, 90};
        int sum = 0;

        for (int k = 0; k < numbers.length; k++){
            sum += numbers [k];
        }
        int average = sum / numbers.length;

    System.out.println("The average grade is: "+average);

    //opgave 25
    //Scenario: Ugens temperaturer: {18, 22, 20, 25, 19, 21, 23} (°C).
    //
    //Opgave: Find:
    //
    //Gennemsnits temperatur
    //Varmeste dag
    //Koldeste dag
    //Antal dage over 20°C

    int [] temp = {18, 22, 20, 25, 19, 21, 23};
    int gennemsnit = 0;

    for (int g = 0; g < temp.length; g++){
        gennemsnit += numbers [g];
    }
   int average1 = gennemsnit/temp.length;
    System.out.println(average1);








}
