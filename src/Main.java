import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

//        Q1.
        int[] numbers = new int[3];
        int number;
        System.out.println("==========================");
        System.out.print("Input first number: ");
        number = scanner.nextInt();
        System.out.println();
        numbers[0] = number;
        System.out.print("Input second number: ");
        number = scanner.nextInt();
        System.out.println();
        numbers[1] = number;
        System.out.print("Input third number: ");
        number = scanner.nextInt();
        System.out.println();
        numbers[2] = number;
        double smallestNumber = smallestNumber(numbers);
        System.out.println("The smallest values is " + smallestNumber);

//        Q2.
        System.out.println("==========================");
        System.out.println("Enter a number: ");
        int numberQ2 = scanner.nextInt();
        String numberType = numberType(numberQ2);

        if(numberType.equals("Zero"))
            System.out.println("Entered number is Zero");
        else if (numberType.equals("Negative")) {
            System.out.println("Entered number is Negative");

        }
        else
            System.out.println("Entered number is Positive");

//        Q3.
        System.out.println("==========================");
        System.out.println("1. A password must have at least eight characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits.");
        System.out.println("Input a password (You are agreeing to the above Terms and\n" +
                "Conditions.): ");
        scanner.nextLine();
        String password = scanner.nextLine();
        boolean validpass = passwordValidation(password);
        if (validpass)
            System.out.println("Password is valid: " + password);
        else
            System.out.println("Password is not valid: " + password);






    }

    public static int smallestNumber(int[] numbers){
        int smallest = numbers[0];
        if (smallest > numbers[1]){
            smallest = numbers[1];
        }
        if (smallest > numbers[2])
            smallest = numbers[2];
        return smallest;
    }

    public static String numberType(int number){

        if (number == 0)
            return "Zero";
        else if (number < 0) {
            return "Negative";
        }
        else
            return "Positive";
    }

    public static boolean passwordValidation(String password){
        boolean firstCondition = true;
        boolean secondCondition = true;
        boolean thirdCondition = true;




        int condition2Counter = 0;
        int digitCounter = 0;

        char[] stringInChar = password.toCharArray();
        if (stringInChar.length < 8){
            firstCondition = false;
            System.out.println("----------------------------------------------");
            System.out.println("password length should be 8 or more");



        }



        for (int i = 0; i < stringInChar.length; i++ ){
            if ( !(Character.isAlphabetic(stringInChar[i] ) || Character.isDigit(stringInChar[i]))){
                secondCondition = false;
                System.out.println("----------------------------------------------");
                System.out.println("password must only contains letters and digits");


            }

            if(Character.isDigit(stringInChar[i]))
                digitCounter++;
        }
        if (digitCounter < 2){
            thirdCondition = false;
            System.out.println("----------------------------------------------");
            System.out.println("password should contains at least two digits");


        }


        if (firstCondition && secondCondition && thirdCondition)
            return true;
        else
            return false;
    }
}