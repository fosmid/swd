// Fig. 28.7: Server.java
// Server side of connectionless client/server computing with datagrams.

import javax.swing.*;
import javax.xml.crypto.Data;
import java.awt.*;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

/**
 * ServerTest class instantiates a Server application window
 * for English-Morse translator back end.
 *
 * Modified from the examples provided in the Java textbook by
 * Deitel and Associates, Inc. and published by
 * Pearson Education, Inc. All Rights Reserved
 *
 */
public class Server extends JFrame 
{
   /**
    * Display area for the messages received for debugging in the server class
    */
   private JTextArea displayArea; // displays packets received
   /**
    * Datagram socket to connect to clients
    */
   private DatagramSocket socket; // socket to connect to client

   /**
    * Server constructor that sets up the server window and the socket for data connection
    */
   //set up GUI and DatagramSocket
   public Server()
   {
      super("Server");

      displayArea = new JTextArea(); // create displayArea
      add(new JScrollPane(displayArea), BorderLayout.CENTER);
      setSize(400, 300); // set size of window
      setVisible(true); // show window

      try // create DatagramSocket for sending and receiving packets
      {
         socket = new DatagramSocket(5000);
      } 
      catch (SocketException socketException) 
      {
         socketException.printStackTrace();
         System.exit(1);
      } 
   }

   /**
    * Wait for packets to arrive, displays data, calls the Morse encoder, then sends it back to the client
     */
   public void waitForPackets()
   {
      while (true) 
      {
         try // receive packet, display contents, return copy to client
         {
            byte[] data = new byte[100]; // set up packet
            DatagramPacket receivePacket = 
               new DatagramPacket(data, data.length);

            socket.receive(receivePacket); // wait to receive packet

            String message = new String(receivePacket.getData(),
                    0, receivePacket.getLength());
            // translate information from received packet to morse code
            displayMessage("\nMessage to translate:" + message);

            String translatedMessage = Morse.encode(message);

            data = translatedMessage.getBytes();
            displayMessage("got data");
            DatagramPacket translatedPacket = new DatagramPacket(data, data.length, receivePacket.getAddress(), receivePacket.getPort());

            sendPacketToClient(translatedPacket); // send packet to client
         } 
         catch (IOException ioException)
         {
            displayMessage(ioException + "\n");
            ioException.printStackTrace();
         } 
      } 
   }

   /**
    * Sends the specified packet to the client.
    * @param receivePacket the packet specified for sending
    */
   //echo packet to client
   private void sendPacketToClient(DatagramPacket receivePacket) 
      throws IOException
   {
      displayMessage("\n\nSending data to client...");

      // create packet to send
      DatagramPacket sendPacket = new DatagramPacket(
         receivePacket.getData(), receivePacket.getLength(), 
         receivePacket.getAddress(), receivePacket.getPort());

      socket.send(sendPacket); // send packet to client
      displayMessage("Packet sent\n");
   }

   /**
    * Manipulates the displayArea in the event-dispatch thread, displays the message
    * @param messageToDisplay String containing the message to dispatch to the displayArea
    */
   // manipulates displayArea in the event-dispatch thread
   private void displayMessage(final String messageToDisplay)
   {
      SwingUtilities.invokeLater(
         new Runnable() 
         {
            public void run() // updates displayArea
            {
               displayArea.append(messageToDisplay); // display message
            } 
         } 
      ); 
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