import java.util.Scanner;

/**
 * Main driver class for the zoo. Creates the default zoo and has three methods for the commandline
 * printlines that allow the user to interact with the zoo by calling the Zoo methods and providing a
 * command-line interface.
 *
 * @author fostermiddleton
 */
public class Main {

    /**
     * Public static Zoo class that establishes our default four animal zoo. Static allows this instance
     * to be accessed by all methods in the class.
     */
    public static Zoo myZoo;

    public static void main(String[] args) {
        //initialize static zoo object
        myZoo = new Zoo();
        myZoo.addAnimal(new Bird("Sweetie", "7", Bird.allowed_species[0]));
        myZoo.addAnimal(new Zebra("Fiona", "16", Zebra.allowed_species[1], "apples"));
        myZoo.addAnimal(new Lion("Jeremy", "10", "male", "old tires"));
        myZoo.addAnimal(new Snake("Popcorn", "2", "14 in", "hognose"));

        //instantiate scanner for user input
        Scanner scan = new Scanner(System.in);

        //Loop around the options in the zoo unless user types "exit"
        while (true) {
            System.out.println("Welcome to the zoo! Type 'exit' to leave the zoo.");
            System.out.println("Select from the following options:");
            System.out.println("1 - Add a new animal");
            System.out.println("2 - Feed the animals");
            System.out.println("3 - See all the animals in the zoo");

            String input = scan.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                System.out.println("Thank you for visiting the zoo!");
                break;
            } else if (input.equals("1")) {
                addAnimal();
            } else if (input.equals("2")) {
                feedAnimals();
            } else if (input.equals("3")) {
                seeAnimals();
            }
        }
    }

    /**
     * Method for accessing the decision tree for adding an animal. Also continues to ask for valid input
     * until valid input is provided for each Zoo method.
     */
    public static void addAnimal() {
        Scanner scan = new Scanner(System.in);
        while (true) {
            System.out.println("We're excited to welcome another animal! Type 'exit' to return to options.");
            System.out.println("What kind of animal would you like to add?");
            System.out.println("1 - Zebra");
            System.out.println("2 - Lion");
            System.out.println("3 - Snake");
            System.out.println("4 - Bird");

            String input = scan.nextLine();

            if (input.equals("exit")) {
                break;
            }
            //add animals
            else if (input.equals("1") || input.equals("2") || input.equals("3") || input.equals("4")) {
                String type = input;
                System.out.println("What is this animal's name?");
                String name = scan.nextLine();
                System.out.println("What is this animal's age (in years)?");
                String age;
                while (true) {
                    input = scan.nextLine();
                    try {
                        int value = Integer.parseInt(input);
                        age = String.valueOf(value);
                        break;
                    } catch (NumberFormatException e) {
                        System.out.println("Please input an integer for age in years.");
                    }
                }

                if (type.equals("1")) {
                    String species;
                    //zebra
                    System.out.println("What kind of zebra is " + name + "?");
                    int count = 1;
                    for (String zebra : Zebra.allowed_species) {
                        System.out.println(count + " - " + zebra);
                        count++;
                    }
                    while (true) {
                        input = scan.nextLine();
                        int value = -1000;
                        try {
                            value = Integer.parseInt(input);
                        } catch (NumberFormatException e) {
                            System.out.println("Please select a valid species.");
                        }
                        if (value <= Zebra.allowed_species.length && value > 0) {
                            species = Zebra.allowed_species[value - 1];
                            break;
                        }
                    }

                    System.out.println("What is " + name + "'s favorite treat?");
                    String treat = scan.nextLine();

                    myZoo.addAnimal(new Zebra(name, age, species, treat));

                } else if (type.equals("2")) {
                    //lion
                    String gender;
                    System.out.println("Is " + name + " male or female? (M/F)");
                    while (true) {
                        gender = scan.nextLine();
                        if (gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F")) {
                            if (gender.equalsIgnoreCase("M")) {
                                gender = "male";
                            } else {
                                gender = "female";
                            }
                            break;
                        } else {
                            System.out.println("Please select a valid sex.");
                        }
                    }

                    System.out.println("What is " + name + "'s favorite toy?");
                    String toy = scan.nextLine();

                    myZoo.addAnimal(new Lion(name, age, gender, toy));

                } else if (type.equals("3")) {
                    //snake
                    //Snake(String name, String age, String length, String species)
                    String species;
                    System.out.println("What kind of snake is " + name + "?");
                    int count = 1;
                    for (String snake : Snake.allowed_species) {
                        System.out.println(count + " - " + snake);
                        count++;
                    }
                    while (true) {
                        input = scan.nextLine();
                        int value = -1000;
                        try {
                            value = Integer.parseInt(input);
                        } catch (NumberFormatException e) {
                            System.out.println("Please select a valid species.");
                        }
                        if (value <= Snake.allowed_species.length && value > 0) {
                            species = Snake.allowed_species[value - 1];
                            break;
                        } else {
                            System.out.println("Please select a valid species.");
                        }
                    }

                    System.out.println("How long is " + name + "?");
                    String length = scan.nextLine();

                    myZoo.addAnimal(new Snake(name, age, length, species));

                } else if (type.equals("4")) {
                    String species;
                    System.out.println("What kind of bird is " + name + "?");
                    int count = 1;
                    for (String bird : Bird.allowed_species) {
                        System.out.println(count + " - " + bird);
                        count++;
                    }
                    while (true) {
                        input = scan.nextLine();
                        int value = -1000;
                        try {
                            value = Integer.parseInt(input);
                        } catch (NumberFormatException e) {
                            System.out.println("Please select a valid species.");
                        }
                        if (value <= Bird.allowed_species.length && value > 0) {
                            species = Bird.allowed_species[value - 1];
                            break;
                        } else {
                            System.out.println("Please select a valid species.");
                        }
                    }

                    myZoo.addAnimal(new Bird(name, age, species));

                }
                System.out.println("Would you like to add another animal? (Y/N)");
                input = scan.nextLine();
                if (input.equalsIgnoreCase("n")) {
                    break;
                }
            } else {
                System.out.println("Please select a valid animal.");
            }
        }
    }

    /**
     * Method for feeding the animals. Displays a decision menu to the user and validates input to only the animals
     * available.
     */
    public static void feedAnimals(){

        Scanner scan = new Scanner(System.in);
        while (true){
            System.out.println("Which animal would you like to feed? Type exit to go back.");
            int count = 1;
            for (Animal animal : myZoo.getList()) {
                System.out.println(count + " - " + animal.getName() + " the " + animal.getClass().getSimpleName());
                count++;
            }
            String input = scan.nextLine();
            if (input.equals("exit")) {
                break;
            }
            else{
                while (true) {
                    int value = -1000;
                    try {
                        value = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("Please select an animal.");
                        input = scan.nextLine();
                    }
                    if (value <= myZoo.getList().size() && value > 0) {
                        myZoo.feedAnimal(value - 1);
                        break;
                    }
                }
            }
            System.out.println("Would you like to add another animal? (Y/N)");
            input = scan.nextLine();
            while(!input.equalsIgnoreCase("y") && !input.equalsIgnoreCase("n")){
                System.out.println("Would you like to add another animal? (Y/N)");
                input = scan.nextLine();
            }
            if (input.equalsIgnoreCase("n")){
                break;
            }
        }
    }

    /**
     * Gets the list of all animals in the zoo and iterates throught hem, calling the Animal displayAnimal method for each.
     */
    public static void seeAnimals(){
        for (Animal animal : myZoo.getList()) {
            animal.displayAnimal();
        }
    }
}