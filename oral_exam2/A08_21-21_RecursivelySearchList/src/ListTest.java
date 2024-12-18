// Fig. 21.5: ListTest.java
// ListTest class to demonstrate List capabilities.

import com.deitel.datastructurs.EmptyListException;
import com.deitel.datastructurs.List;

import java.security.SecureRandom;
import java.util.Scanner;

/**
 * ListTest class modified from that class by Deitel and Associates, Inc. that
 * implements and tests the List class, also by Deitel, from Fig. 21.3.
 * This class tests the list constructed with print statements,
 * and then also acquries user input for search items for a randomly constructed
 * List.
 *
 * @author KJ Foster-Middleton
 */
public class ListTest {
    public static void main(String[] args) {
        List<Integer> list = new List<>();

        // insert integers in list
        list.insertAtFront(-1);
        //list.print();
        list.insertAtFront(0);
        //list.print();
        list.insertAtBack(1);
        //list.print();
        list.insertAtBack(5);
        //list.print();

        //test the search out
        try {
            //not present
            list.print();
            int searchItem = 7;
            Integer result = list.search(searchItem);
            //should be null
            System.out.printf("%n%d search: result %d%n", searchItem, result);
            list.print();

            //present
            list.print();
            searchItem = -1;
            result = list.search(searchItem);
            //should be -1
            System.out.printf("%n%d search: result %d%n", searchItem, result);
            list.print();

        } catch (EmptyListException emptyListException) {
            emptyListException.printStackTrace();
        }

        List<Integer> randomList = new List<>();
        SecureRandom generator = new SecureRandom();
        //get user searches
        for (int i=0; i<25; i++){
            randomList.insertAtFront(generator.nextInt(99));

        }

        Scanner sc = new Scanner(System.in);
        String input="";
        System.out.println("");
        Integer searchInt = null;
        while (!input.equalsIgnoreCase("exit")){
            System.out.println("What number would you like to search the list for? Type 'exit' to stop searching.");
            input = sc.nextLine();
            //quit if user requests to quit
            if (input.equalsIgnoreCase("exit")){break;}
            //validate input
            try{
                searchInt = Integer.parseInt(input);
            }
            catch(NumberFormatException e){

               System.out.println("Please enter digits only.");
               continue;
            }
            //search the list
            Integer result = randomList.search(searchInt);
            System.out.printf("%nYou searched for %d. Result: %d%n", searchInt, result);
            if (result == null){
                System.out.println("Number not found.");
            }
            else { System.out.println("Number found!");}

        }

        System.out.println("The list was: ");
        randomList.print();
    }
} // end class ListTest


/**************************************************************************
 * (C) Copyright 1992-2014 by Deitel & Associates, Inc. and               *
 * Pearson Education, Inc. All Rights Reserved.                           *
 *                                                                        *
 * DISCLAIMER: The authors and publisher of this book have used their     *
 * best efforts in preparing the book. These efforts include the          *
 * development, research, and testing of the theories and programs        *
 * to determine their effectiveness. The authors and publisher make       *
 * no warranty of any kind, expressed or implied, with regard to these    *
 * programs or to the documentation contained in these books. The authors *
 * and publisher shall not be liable in any event for incidental or       *
 * consequential damages in connection with, or arising out of, the       *
 * furnishing, performance, or use of these programs.                     *
 *************************************************************************/
