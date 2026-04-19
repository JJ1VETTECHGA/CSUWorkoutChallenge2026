import java.util.ArrayList;
import java.util.Scanner;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Workout Wizard
 *
 * This program collects user fitness information and sends the user
 * to a workout plan based on the selected option:
 * L = LowPlan
 * M = ModeratePlan
 * I = InsanePlan
 *
 * The goal is to organize user input and then call the proper child class
 * to display the selected workout plan.
 */
public class WorkoutWizardMain {
    // Inheritance variables that child classes may inherit later

    protected final AtomicReference<String> name = new AtomicReference<String>();
    protected int age;
    protected double weight;
    protected String plan;

    //Empty constructor
    public WorkoutWizardMain() {

    }

    public static void main(String[] args) {

        //Create Scanner for user input
        Scanner input = new Scanner(System.in);

        //Create ArrayList to temporary store user input as Strings
        ArrayList<String> dataList = new ArrayList<>();

        //Display welcome message and explain plan options
        System.out.println("Welcome to Workout Wizard!");
        System.out.println("Created by: \n" +
                "McCarty, " + "Ron and JJ");

        //Ask for user's name and store it
        System.out.println("Please enter your name: ");
        //System.out.println("1st input");
        dataList.add(input.nextLine());

        //Ask for user's age and store it
        System.out.println("Please enter your age: ");
        System.out.println("2st input");
        dataList.add(input.nextLine());

        //Ask for user's weight and store it
        System.out.println("Please enter your weight: ");
        System.out.println("3st input");
        dataList.add(input.nextLine());

        //Ask for the workout plan choice and store it
        System.out.println("4th input");
        Scanner choice = new Scanner(System.in);
        System.out.println("Please enter your plan choice: ");
        dataList.add(choice.nextLine());

        //Display user input back for testing/debugging
        System.out.println("dataList");
        System.out.println(dataList);

        //Check which plan the user selected
        // If the user chose LowPlan, create a LowPlan object
        if(dataList.get(3).equalsIgnoreCase("L")){
            System.out.println("You have chosen L, " + " LowPlan " + dataList);
        }


        // Later:
        // LowPlan low = new LowPlan(userData);
        // low.displayPlan();


        // If the user chose ModeratePlan, create a ModeratePlan object

        // Later:
        // ModeratePlan moderate = new ModeratePlan(userData);
        // moderate.displayPlan();


        // If the user chose InsanePlan, ask for distance and create InsanePlan object
        //if(choice.equalsIgnore([name, age, weight, Plan])

        while (dataList.get(3).equalsIgnoreCase("I")) {
            System.out.println("You have chosen the INSANE workout " +
                    "prepare yourself and stretch accordingly");
            System.out.println("Data List = " + dataList);
            InsanePlan distance = new InsanePlan(InsanePlan();
            break;


            // Ask for distance because InsanePlan uses miles traveled

            // Later:
            // InsanePlan insane = new InsanePlan(userData);
            // insane.displayPlan();


            // If user enters an invalid choice

            //Close scanner
            //input.close();
        }
    }
}







