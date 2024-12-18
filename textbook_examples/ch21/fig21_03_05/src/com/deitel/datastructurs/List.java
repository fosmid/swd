// Fig. 21.3: List.java
// ListNode and List class declarations.
package com.deitel.datastructurs;

// class to represent one node in a list
class ListNode<T> {
    // package access members; List can access these directly
    T data; // data for this node
    ListNode<T> nextNode; // reference to the next node in the list

    // constructor creates a ListNode that refers to object
    ListNode(T object) {
        this(object, null);
    }

    // constructor creates ListNode that refers to the specified
    // object and to the next ListNode
    ListNode(T object, ListNode<T> node) {
        data = object;
        nextNode = node;
    }

    // return reference to data in node
    T getData() {
        return data;
    }

    // return reference to next node in list
    ListNode<T> getNext() {
        return nextNode;
    }
} // end class ListNode<T>

// class List definition
public class List<T> {
    private ListNode<T> firstNode;
    private ListNode<T> lastNode;
    private String name; // string like "list" used in printing

    // constructor creates empty List with "list" as the name
    public List() {
        this("list");
    }

    // constructor creates an empty List with a name
    public List(String listName) {
        name = listName;
        firstNode = lastNode = null;
    }

    // insert item at front of List
    public void insertAtFront(T insertItem) {
        if (isEmpty()) // firstNode and lastNode refer to same object
            firstNode = lastNode = new ListNode<T>(insertItem);
        else // firstNode refers to new node
            firstNode = new ListNode<T>(insertItem, firstNode);
    }

    // insert item at end of List
    public void insertAtBack(T insertItem) {
        if (isEmpty()) // firstNode and lastNode refer to same object
            firstNode = lastNode = new ListNode<T>(insertItem);
        else // lastNode's nextNode refers to new node
            lastNode = lastNode.nextNode = new ListNode<T>(insertItem);
    }

    // remove first node from List
    public T removeFromFront() throws EmptyListException {
        if (isEmpty()) // throw exception if List is empty
            throw new EmptyListException(name);

        T removedItem = firstNode.data; // retrieve data being removed

        // update references firstNode and lastNode
        if (firstNode == lastNode)
            firstNode = lastNode = null;
        else
            firstNode = firstNode.nextNode;

        return removedItem; // return removed node data
    } // end method removeFromFront

    // remove last node from List
    public T removeFromBack() throws EmptyListException {
        if (isEmpty()) // throw exception if List is empty
            throw new EmptyListException(name);

        T removedItem = lastNode.data; // retrieve data being removed

        // update references firstNode and lastNode
        if (firstNode == lastNode)
            firstNode = lastNode = null;
        else // locate new last node
        {
            ListNode<T> current = firstNode;

            // loop while current node does not refer to lastNode
            while (current.nextNode != lastNode)
                current = current.nextNode;

            lastNode = current; // current is new lastNode
            current.nextNode = null;
        }

        return removedItem; // return removed node data
    }

    // determine whether list is empty
    public boolean isEmpty() {
        return firstNode == null; // return true if list is empty
    }

    // output list contents
    public void print() {
        if (isEmpty()) {
            System.out.printf("Empty %s%n", name);
            return;
        }

        System.out.printf("The %s is: ", name);
        ListNode<T> current = firstNode;

        // while not at end of list, output current node's data
        while (current != null) {
            System.out.printf("%s ", current.data);
            current = current.nextNode;
        }

        System.out.println();
    }

    /*
     * 21.21 (Recursively Search a List) Modify the List class of Fig. 21.3 to include method search that
     * recursively searches a linked-list object for a specified value. The method should return a reference
     * to the value if it’s found; otherwise, it should return null. Use your method in a test program that
     * creates a list of integers.
     * The program should prompt the user for a value to locate in the list.
     */

    /**
     * Public version of the search function. Takes just the thing to be searched
     * and then passes it to the inner class search function that accesses
     * the first list node.
     * @param searchItem item to be searched for; in the ListTest case, an Integer
     * @return the T object received from the private recursive search function
     */
    public T search(T searchItem){
        //private search function that starts at the first node of the list
        return search(searchItem,firstNode);
    }

    /**
     * Private inner class search function. Accesses the firstNode private item
     * of a list class to begin the search. Returns null if: the list is empty,
     * the current node is the last node. Returns the node data if the current node is
     * equal to the search term. Calls the function again on the next node if none of
     * the above apply, going through the whole list recursively.
     * @param searchItem term to be searched for
     * @param node listnode object to be searched
     * @return null, the node data that is equal to the search term, or a recursive function call to search next node.
     */
    private T search(T searchItem, ListNode node){
        //if there's nothing in the list, there's nothing there
        if (isEmpty()){
            return null;
        }
        //if the node IS the search item, then it's there.
        else if (node.data.equals(searchItem)){
            return (T) node.data;
        }
        //if we've reached the end of the list
        else if (node.nextNode == null){
            return null;
        }
        //keep going down the list
        else{ return search(searchItem, node.nextNode);}
    }
} // end class List<T>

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
