/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.quickchat;

/**
 *
 * @author Lehakoe Theko Baholo
 */
import java.util.Scanner;
import java.util.Random;
import java.io.*;

  class Message
   {
      //Attributes for the messages class
      private int numOfMessagesSent;
      private static int totalMessages = 0;
      private String messageID;
      private String recipient;
      private String textMessage;
      private String messageHash;
      
      
    
      //method generateMessageID() creates the 10 digit number for messageID
      private String generateMessageID() 
      {
        Random random = new Random(); 
        
        //generates a 10 digit number
        long ID = 1000000000L + (long)(random.nextDouble() * 9000000000L); //ID is first declared to long before being converted to a string.
        
        return String.valueOf(ID);  // converting ID to a string.
       }
      //end of generateMessageID()
      
      
      
      //method that creates the message Hash
       private String createMessageHash()
       {
           String hash; // variable that will hold the messageHash
         if (messageID == null || textMessage.isEmpty() || textMessage == null)
         {
          System.out.println("No data for creating message hash"); 
         }

         String hashPrefix = messageID.substring(0, 2); //first two characters from ID
         String[] words = textMessage.trim().split("\\s+"); 
         String firstWord = words[0]; 
         String lastWord = words[words.length - 1];

         String combinedHash = hashPrefix + ":" + numOfMessagesSent + ":" + firstWord + lastWord; //// Combining
         hash = combinedHash.toUpperCase(); 
         return hash;
         }
       //end of createMessageHash()
       
       
       
       
       //Message class Constructor
       public Message(int messageNum, String recpt, String text) 
       {
            recipient = recpt;
            textMessage = text;
            numOfMessagesSent = messageNum;
        
            messageID = generateMessageID(); //messageID is assigned to generateMessageID()
            messageHash = createMessageHash(); //messageHash is assigned to createMessageHash()
       }
       //end of constructor
       
       
    //checks if the messageID has 10 digits
      public Boolean checkMessageID(String messageID)
      {
       Boolean validMessageID = false;
       
       if (messageID != null && messageID.matches("{10}"))
       {
           validMessageID = true;
       }
       
       return validMessageID;
      }
      //end of checkMessageID
      
      
      
      //deletes message
      public void deleteMessage()
        {
          textMessage = "";
          recipient = "";
          messageHash = "";
        }
      //end of deleteMessage()
      
      
      
      public String SentMessage(Scanner input) 
       {
           while(true)
         {
          //Scanner input = new Scanner(System.in);
          System.out.println("\n*** Message Options ***");
          System.out.println("\t  1. Send Message");
          System.out.println("\t  2. Delete Message");
          System.out.println("\t  3. Store Message");
          System.out.print("Choose option: ");
        
          int choice = input.nextInt();

            switch (choice) 
             {

                case 1:
                     totalMessages++;
                    return "Message successfully sent";
                

                case 2:
                    System.out.print("Please enter 0 to delete message :");

                     int deleteMessage = input.nextInt();
                    input.nextLine();
                    
                    if (deleteMessage == 0)
                    {
                       deleteMessage();

                       return "Message deleted successfully";
                     }
                     
                 case 3:
                   storeMessage();
                   return "Message stored successfully";
                   

                default:
                     return "Choice is INVALID\n Please a enter number from 1 to 3 ONLY";
                
                 
             }
           }
      
        }
        
         public String checkRecipientCell(String recipient)
         {
             
           if (recipient.matches("^(\\+27|0)[0-9]{9}$"))
          {
            return "Valid Recipient Cellphone number";
          }

           return "Invalid Recipient Cellphone number";
         }
        
        public String printMessages() 
        {  
           String display = "";
           display = "Message ID: " + messageID +"\nHash: " + messageHash +"\nRecipient: " + recipient +"\nMessage: " + textMessage;
           return display;    
                
        }
        
        public int returnTotalMessages()
        {
          return totalMessages;
        }
        
       public void storeMessage()
{
    try
    {
        File file = new File("messages.json");

        StringBuilder json = new StringBuilder();

        // Read existing file
        if (file.exists() && file.length() > 0)
        {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;

            while ((line = reader.readLine()) != null)
            {
                json.append(line);
            }
            reader.close();
        }

        String content = json.toString().trim();

        
        if (content.isEmpty())
        {
            content = "[]";
        }

        // Remove bracket ]
        if (content.endsWith("]"))
        {
            content = content.substring(0, content.length() - 1);
        }

        StringBuilder updated = new StringBuilder(content);

        
        if (!content.equals("["))
        {
            updated.append(",");
        }

        
        updated.append("{")
               .append("\"messageID\":\"").append(messageID).append("\",")
               .append("\"recipient\":\"").append(recipient).append("\",")
               .append("\"message\":\"").append(textMessage).append("\",")
               .append("\"hash\":\"").append(messageHash).append("\"")
               .append("}");

       
        updated.append("]");

        
        FileWriter writer = new FileWriter(file);
        writer.write(updated.toString());
        writer.close();

        System.out.println("Message stored in JSON array successfully.");
     }
     catch (IOException e)
     {
        System.out.println("Error storing message: " + e.getMessage());
      }
       }
        public String getMessageID()
        {
            return messageID;
         }

        public String getMessageHash() 
        {
             return messageHash;
        }

        public String getRecipient()
        {
             return recipient;
        }

        public String getTextMessage() 
        {
            return textMessage;
        }

        
    }
public class QuickChat
{
	public static void main(String[] args) {
	    Scanner input = new Scanner(System.in);
	     boolean endOfApplication = false;
	     int messageCount = 0;
	      String cellphone;
	      String message;
	     // int messageCharCount = message.length;
	      int charDifference;
	     
	       
	    
	    greetings();
	    
	    
	    while (endOfApplication == false)
	    {
	        userOptions();
	        
	      int choiceNum = input.nextInt();
          input.nextLine();
	       
	      
	      switch(choiceNum){
	      case 1:
	         System.out.print("How many messages do you want to send? ");
                    int numMessagesAllowed = input.nextInt();
                    input.nextLine();

                    
                    for (int i = 0; i < numMessagesAllowed; i++)
                    {
                        messageCount++;

                        System.out.println("\nEnter Message " + messageCount + " details (Click ENTER)");
                         input.nextLine(); 

                        while (true)
                        {
                             System.out.print("Enter recipient cell number: ");
                            cellphone = input.nextLine();

                            Message tempMessage = new Message(messageCount, cellphone, "temp");

                             String result = tempMessage.checkRecipientCell(cellphone);

                            System.out.println(result);

                                 if (result.equals("Valid Recipient Cellphone number"))
                                     {
                                         System.out.println("Cellphone number successfully captured");
                                         break;
                                     }
                              System.out.println("Cellphone number is incorrectly formatted or does not contain an international code ");
                              System.out.println("\nPlease enter a valid cellphone number.\n");
                        }
                        System.out.print("Enter message (max 250 characters): ");
                        message = input.nextLine();
                        

                        
                        if (message.length()  > 250)
                        {
                            System.out.println("Message too long (max 250 characters).");
                            System.out.println("Message exceeds 250 by "+ (message.length() - 250) );
                            messageCount--;
                            continue;
                        }
                        

                        Message userMessage =
                                new Message(messageCount, cellphone, message);

                        
                        System.out.println(userMessage.checkRecipientCell(cellphone));

                      
                        
                        String result = userMessage.SentMessage(input);

                        System.out.println(result);

                        
                        System.out.println("\n*** Message Summary ***");
                        System.out.println(userMessage.printMessages());
                        
                        System.out.println("Total messages sent: " + userMessage.returnTotalMessages());
                    }
 
	          
	          break;
	          
	       case 2:
	           System.out.println("\t ...Coming Soon... \n");
	           break;
	           
	       case 3:
	           System.out.println("\n QuickChat is closing...Goodbye!");
	           endOfApplication = true;
	           
	           break;
	           
	       default: 
	       System.out.println(" ");
	       System.out.println("\t Try Again. Please a enter number from 1 to 3 ONLY");
	        System.out.println(" ");
	       
	       
	      }
	         
	       
	 }
	    
	}
	
	public static void greetings()
	{
	    System.out.println("Welcome to QuickChat");
	    
	}
	
	public static void userOptions()
	{
	    System.out.println("\n\t  1. Send Messages");
	    System.out.println("\t  2. Show recent Messages");
	    System.out.println("\t  3. Quit");
	    
	    System.out.print("\n Please enter choice number: ");
	}
}
