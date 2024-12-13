// Fig. 28.9: Client.java
// Client side of connectionless client/server computing with datagrams.

import javax.swing.*;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeListener;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketException;

/**
 * Client class for building the English-Morse translator client window.
 *
 * Modified from the examples provided in the Java textbook by
 * Deitel and Associates, Inc. and published by
 * Pearson Education, Inc. All Rights Reserved.
 *
 */
public class Client extends JFrame {
   /**
    * Enter field for the message to be translated
    */
   private JTextField enterField; // for entering messages
   //buttons to swap between translation modes
   /**
    * Button to select the language to translate FROM. This button is for "from English"
    */
   private JToggleButton englishToMorse_button = new JToggleButton("English");
   /**
    * Button to select the language to translate FROM. This button is for "from Morse"
    */
   private JToggleButton morseToEnglish_button=new JToggleButton("Morse");
   /**
    * Area to display translated messages. Fairly large to accommodate large strings.
    */
   private JTextArea displayArea; // for displaying messages
   /**
    * Socket for connecting to server
    */
   private DatagramSocket socket; // socket to connect to server
   /**
    * Layout for arranging all elements on the frame
    */
   private GridBagLayout layout;
   /**
    * Constraints for the arrangement layout
    */
   private final GridBagConstraints c; // layout's constraints


   /**
    * Integer constraining the length of the message for translation
    */
   int maxLength = 200;
   //regex for filtering the textfield for english-to-morse translation
   /**
    * Regular expression for filtering the textfield for english-to-morse translation
    */
   String ETM_regex = "[A-Za-z\\d ]+";
   //regex for filtering the textfield for morse to english translation
   /**
    * Regular expression for filtering the textfield for morse-to-english translation
    */
   String MTE_regex = "[. -]+";
   /**
    * DocumentFilter to only allow alphanumeric characters and spaces
    */
   DocumentFilter englishToMorse_DF = createDF(ETM_regex);
   /**
    * DocumentFilter to only allow . - and spaces.
    */
   DocumentFilter morseToEnglish_DF = createDF(MTE_regex);

   /**
    * Constructor to build the client window components and set up the data socket
    */
   public Client()
   {
      //set name
      super("Morse-English Translator");

      layout = new GridBagLayout();
      setLayout(layout); // set frame layout
      c = new GridBagConstraints(); // instantiate constraints
      c.anchor = GridBagConstraints.FIRST_LINE_START;
      c.fill = GridBagConstraints.HORIZONTAL;



      enterField = createDocumentFilterTF("",englishToMorse_DF);
      englishToMorse_button.setSelected(true);
      enterField.addMouseListener(
        new MouseAdapter(){
           @Override
           public void mouseClicked(MouseEvent e) {
               enterField.setText("");
           }
        }
      );
      enterField.addActionListener(
         new ActionListener() 
         { 
            public void actionPerformed(ActionEvent event)
            {
               try // create and send packet
               {
                  // get message from textfield 
                  String message = event.getActionCommand();
                  displayArea.append("\nTranslating... \n");

                  byte[] data = message.getBytes(); // convert to bytes
         
                  // create sendPacket
                  DatagramPacket sendPacket = new DatagramPacket(data, 
                     data.length, InetAddress.getLocalHost(), 5000);

                  socket.send(sendPacket); // send packet
                  displayArea.setCaretPosition(
                     displayArea.getText().length());
               } 
               catch (IOException ioException) 
               {
                  displayMessage(ioException + "\n");
                  ioException.printStackTrace();
               } 
            } 
         } 
      );
      c.fill = GridBagConstraints.HORIZONTAL;
      c.gridx = 0;
      c.gridy = 0;
      c.gridwidth = 3;
      c.insets = new Insets(20,20,10,20);
      enterField.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,16));
      add(enterField, c);

      JTextArea text = new JTextArea("Convert from...");
      text.setEditable(false);
      c.gridx = 0;
      c.gridy = 1;
      c.weightx = 0;
      c.gridwidth = 1;
      c.gridheight = 2;
      c.insets = new Insets(0,20,0,0);
      layout.setConstraints(text, c); // set constraints
      text.setFont(new Font(Font.SANS_SERIF,Font.ITALIC,16));
      add(text); // add component

      //reset insets
      c.insets = new Insets(0,0,0,0);

      ButtonGroup group = new ButtonGroup();
      group.add(englishToMorse_button);
      englishToMorse_button.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            enterField.setText("");
            AbstractDocument document = (AbstractDocument) enterField.getDocument();
            document.setDocumentFilter(englishToMorse_DF);
         }
      });
      c.gridx = 1;
      c.gridy = 1;
      c.weightx = 1;
      c.gridwidth = 1;
      c.gridheight = 2;
      englishToMorse_button.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,16));
      layout.setConstraints(englishToMorse_button, c); // set constraints
      add(englishToMorse_button); // add component

      group.add(morseToEnglish_button);
      morseToEnglish_button.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            enterField.setText("");
            AbstractDocument document = (AbstractDocument) enterField.getDocument();
            document.setDocumentFilter(morseToEnglish_DF);
         }
      });
      c.gridx = 2;
      c.gridy = 1;
      c.weightx = 1;
      c.gridwidth = 1;
      c.gridheight = 2;
      c.insets = new Insets(0,0,0,20);
      morseToEnglish_button.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,16));
      layout.setConstraints(morseToEnglish_button, c); // set constraints
      add(morseToEnglish_button); // add component


      displayArea = new JTextArea();
      displayArea.setWrapStyleWord(true);
      displayArea.setLineWrap(true);

      displayArea.setEditable(false);
      displayArea.setFont(new Font(Font.SANS_SERIF,Font.PLAIN,20));
      JScrollPane scrollPane = new JScrollPane(displayArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
      c.fill = GridBagConstraints.BOTH;
      c.weighty = 0.8;   //request any extra vertical space
      c.weightx = 1.0; //request any extra horizontal space
      c.anchor = GridBagConstraints.PAGE_END; //bottom of space
      c.insets = new Insets(40,20,20,20);  //top padding
      c.gridx = 0;       //aligned with first column
      c.gridwidth = 3;   //3 columns wide
      c.gridy = 2;       //third row
      add(scrollPane, c);


      try // create DatagramSocket for sending and receiving packets
      {
         socket = new DatagramSocket();
      } 
      catch (SocketException socketException) 
      {
         socketException.printStackTrace();
         System.exit(1);
      } 
   } 


   /**
    * Method to wait for packets to arrive from Server, display packet contents
    */
   public void waitForPackets()
   {
      while (true) 
      {
         try // receive packet and display contents
         {
            byte[] data = new byte[100]; // set up packet
            DatagramPacket receivePacket = new DatagramPacket(
               data, data.length);

            socket.receive(receivePacket); // wait for packet

            // display packet contents
            displayArea.setText("");
            displayMessage(new String(receivePacket.getData(),
                  0, receivePacket.getLength()));
         } 
         catch (IOException exception) 
         {
            displayMessage(exception + "\n");
            exception.printStackTrace();
         } 
      } 
   }

   // manipulates displayArea in the event-dispatch thread

   /**
    * Manipulates the displayArea in the event-dispatch thread, displays the message
    * @param messageToDisplay String containing the message to dispatch to the displayArea
    */
   private void displayMessage(final String messageToDisplay)
   {
      SwingUtilities.invokeLater(
         new Runnable()
         {
            public void run() // updates displayArea
            {
               displayArea.append(messageToDisplay);
            }
         }  
      ); 
   }

   /**
    * Creates a filtered JTextField using DocumentFilter. Limits the total number of characters
    * in the text field to 10, and the total numbers before or after an optional decimal to 6.
    * @return JTextField with appropriate filtration
    */
   private JTextField createDocumentFilterTF(String message, DocumentFilter df){

      JTextField field = new JTextField();

      AbstractDocument document = (AbstractDocument) field.getDocument();
      //regex means any lowercase a-z characters, digits, or space of any quantity 1-infinity
      document.setDocumentFilter(df);
      field.setText(message.toLowerCase());
      return field;
   }


   /**
    * addComponent method modified from fig35_21-22. Provides concise way to
    * add any component of a specified size
    * @param component Swing component to be placed in JFrame
    * @param row Integer of grid row to be placed in
    * @param column Integer of grid column to be placed in
    * @param width Integer of component width
    * @param height Integer of component height
    */
   private void addComponent(Component component,
                             int row, int column, int width, int height)
   {
      c.gridx = column;
      c.gridy = row;
      c.gridwidth = width;
      c.gridheight = height;
      layout.setConstraints(component, c); // set constraints
      add(component); // add component
   }

   /**
    * Creates a document filter based on the String with a regular expression for allowed characters
    * @param regex String containing a regular expression of allowed characters
    * @return DocumentFilter that will filter the text field it's applied to
    */
   private DocumentFilter createDF(String regex){
       return new DocumentFilter(){
         public void replace(FilterBypass fb, int offset, int length, String str, AttributeSet attributes)
                 throws BadLocationException {
            String text = fb.getDocument().getText(0, fb.getDocument().getLength());
            text += str;
            if ((fb.getDocument().getLength() + str.length() - length) <= maxLength && text.matches(regex)) {
               super.replace(fb, offset, length, str, attributes);
            }
         }

         public void insertString(FilterBypass fb, int offset, String str, AttributeSet attributes)
                 throws BadLocationException {
            String text = fb.getDocument().getText(0, fb.getDocument().getLength());
            text += str;
            if ((fb.getDocument().getLength() + str.length()) <= maxLength && text.matches(regex)) {
               super.insertString(fb, offset, str, attributes);
            }  else { Toolkit.getDefaultToolkit().beep();}
         }
      };

   }
}


/**************************************************************************
 * (C) Copyright 1992-2018 by Deitel & Associates, Inc. and               *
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
