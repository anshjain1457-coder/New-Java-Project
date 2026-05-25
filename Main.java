import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        
        //Variables
        String name;
        int age;
        int Std;
        int percentage;
        boolean yesorno;

        Scanner scanner = new Scanner(System.in);

        //For the inputs
        System.out.print("Enter your name: \n");
        name = scanner.nextLine();

        System.out.print("Enter your age:\n ");
        age = scanner.nextInt();

        System.out.println("Enter your STD(Standard): \n");
        Std = scanner.nextInt();

        System.out.print("What is your percentage(%) in " + Std + ".\n" );
        percentage= scanner.nextInt();

        System.out.print("Do you like Cricket(true/false): \n");
        yesorno = scanner.nextBoolean();

        scanner.close();

        //For the name(if and else)
        if(name.contains("Daksh")){
            System.out.println("Hello Gota Boy!\n");
        }
        else if(name.isEmpty()){
            System.out.println("Please Enter your name \n");
        }
        else{
            System.out.println("Hello " + name + ".\n");
        }


        //For the age
        if(age >= 60){
        System.out.println("You are a Senior.\n");
        }
        else if(age >= 40){
        System.out.println("You are an Old Adult.\n");
        }
        else if(age >= 30){
        System.out.println("You are an Adult.\n");
        }
        else if(age >= 18){
        System.out.println("You are a Young Adult.\n");
        }
        else if(age >= 13){
        System.out.println("You are a Teenager.\n");
        }
        else if(age >= 5){
        System.out.println("You are a Child.\n");
        }
        else if(age >= 0){
        System.out.println("You are a Kid.\n");
        }
        else{
        System.out.println("Invalid age.\n");
        }

        
        //For the percentage
        if(percentage >=90){
            System.out.println("Very Very Good! for getting " + percentage + "%\n");
        }
        else if(percentage >=80){
            System.out.println("VeryGood! for getting " + percentage + "%\n");
        }
        else if(percentage ==77){
            System.out.println("I think you are Gota Boy! 😎\n");
        }
        else if(percentage >=70){
            System.out.println("Good!\n");
        }
        else {
            System.out.println("Failed \n");
        }
        

        //For yes or no
        if(yesorno == true){
            System.out.println("I will give you Pani Puri ❤️\n");
        }
        else{
            System.out.println("No Pani Puri for you! \n");
        }

    }
}