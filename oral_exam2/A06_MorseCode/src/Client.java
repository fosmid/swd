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

public class Client extends JFrame {
   private JTextField enterField; // for entering messages
   private JToggleButton englishToMorse_button = new JToggleButton("English");
   private JToggleButton morseToEnglish_button=new JToggleButton("Morse");

   private JTextArea displayArea; // for displaying messages
   private DatagramSocket socket; // socket to connect to server
   private GridBagLayout layout;
   private final GridBagConstraints constraints; // layout's constraints

   int maxLength = 30;
   String ETM_regex = "[a-z\\d ]+";
   String MTE_regex = "[. -]+";
   DocumentFilter englishToMorse_DF = createDF(ETM_regex);
   DocumentFilter morseToEnglish_DF = createDF(MTE_regex);

   // set up GUI and DatagramSocket
   public Client()
   {
      super("Client");

      layout = new GridBagLayout();

      setLayout(layout); // set frame layout
      constraints = new GridBagConstraints(); // instantiate constraints
      constraints.fill = GridBagConstraints.HORIZONTAL;

      constraints.weightx = 10;
      constraints.weighty = 2;

      enterField = createDocumentFilterTF("type message here",englishToMorse_DF);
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
                  displayArea.append("\nSending message: " +
                     message + "\n");

                  byte[] data = message.getBytes(); // convert to bytes
         
                  // create sendPacket
                  DatagramPacket sendPacket = new DatagramPacket(data, 
                     data.length, InetAddress.getLocalHost(), 5000);

                  socket.send(sendPacket); // send packet
                  displayArea.append("Message sent\n");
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
      addComponent(enterField, 0,1,3,1);
      JTextArea text = new JTextArea("Convert from...");
      addComponent(text, 1,1,1,1);

      ButtonGroup group = new ButtonGroup();
      group.add(englishToMorse_button);
      englishToMorse_button.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            enterField = createDocumentFilterTF("",englishToMorse_DF);
         }
      });
      if (englishToMorse_button.isSelected()){
         //enterField.setDocumentFilter;
      }
      addComponent(englishToMorse_button,1,2,1,1);

      group.add(morseToEnglish_button);
      morseToEnglish_button.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
            enterField = createDocumentFilterTF("",morseToEnglish_DF);

         }
      });
      if (morseToEnglish_button.isSelected()){

         AbstractDocument document = (AbstractDocument) enterField.getDocument();
         document.setDocumentFilter(morseToEnglish_DF);
      }
      addComponent(morseToEnglish_button,1,3,1,1);


      displayArea = new JTextArea();
      //add(new JScrollPane(displayArea), BorderLayout.CENTER);

      setSize(400, 300); // set window size
      setVisible(true); // show window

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

   // wait for packets to arrive from Server, display packet contents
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
            displayMessage("\nPacket received:" + 
               "\nFrom host: " + receivePacket.getAddress() + 
               "\nHost port: " + receivePacket.getPort() + 
               "\nLength: " + receivePacket.getLength() + 
               "\nContaining:\n\t" + new String(receivePacket.getData(), 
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
      constraints.gridx = column;
      constraints.gridy = row;
      constraints.gridwidth = width;
      constraints.gridheight = height;
      layout.setConstraints(component, constraints); // set constraints
      add(component); // add component
   }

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
