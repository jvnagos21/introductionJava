import java.util.Scanner;

public class Main {
        public static void main(String[] args){

            Scanner scanner = new Scanner(System.in);

            //VARIABLES SECTION //

            String name;
            int age;
            boolean isStudent;

            System.out.println("Enter your name: ");
            name = scanner.nextLine();

            System.out.print("enter your age: ");
            age = scanner.nextInt();

            System.out.println("Are you a student (true or false");
            isStudent = scanner.nextBoolean();

            // IF STATEMENTS //

            // NAME //
            if(name.isEmpty()){
                System.out.println("You didn't enter your name! 😡" );
            }else{
                System.out.println("Hello " + name + "! 😁👍");
            }


            // AGE //
            if(age >= 65){
                    System.out.println("You are an old man!");
            } else if (age < 0) {
                System.out.print("You haven't been born yet!");
            }
            else if (age == 0){
                System.out.println("You are a baby!");
            }
            else if (age <= 10){
                System.out.println("You are a child!");
            }
            else if (age < 18){
                System.out.println("You are a teenager!");
            }
            else if (age >= 18){
                System.out.println("You are an adult!");
            }

            // IS STUDENT //

            if(isStudent){
                System.out.println("You are a student!");
            }else{
                System.out.println("You are not a student!");
            }

            scanner.close();
        }
}
