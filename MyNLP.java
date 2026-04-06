import java.util.ArrayList;
import java.util.Scanner;

public class MyNLP {

  //arrayLists for the words and computer replies
  private ArrayList<String> wordsList;
  private ArrayList<String> replyList;


  //adds words (user input) and responses (bot responses based on specific words found)
  public MyNLP() {
    wordsList = new ArrayList<>();
    replyList = new ArrayList<>();

    wordsList.add("string");
    replyList.add("A string is a sequence of characters.");

    wordsList.add("2d array");
    replyList.add("A 2D array stores data as a grid (an array of arrays).");

    wordsList.add("array");
    replyList.add("An array stores multiple values in one variable.");

    wordsList.add("loop");
    replyList.add("A loop repeats code multiple times.");

    wordsList.add("variable");
    replyList.add("A variable stores data that can change.");
  }

  /**
  * gets the user input and responds accordingly
  *@return responses based on user choice
  *   (1 = a question, 2 = text files, 3 = closing the bot)
  **/

  public void prompt() {
    Scanner input = new Scanner(System.in);

    boolean keepRunning = true;

    while (keepRunning) {

      System.out.println("\nWelcome to JavaBot!");
      System.out.println("1. Ask a Comp Sci question");
      System.out.println("2. Analyze a text file");
      System.out.println("3. Exit");

      String userInput = input.nextLine();


      //goes to the question section
      if (userInput.equals("1")) {
        System.out.println("Option 1 selected");

        System.out.println("Ask me a question:");
        //makes all inputs lowercase so it shows in the wordsList
        String user = input.nextLine().toLowerCase();

        boolean matchFound = false;


        /* when a user inputs a word, the bot will try to find a match
        if the words matches (exists in the program), then the bot will
          respond with a definition.
        */
        for (int i = 0; i < wordsList.size(); i++) {
          if (user.contains(wordsList.get(i))) {
            System.out.println(replyList.get(i));
            matchFound = true;
            break; //stops the loop
          }
        }

        //prints if the word is not in the program
        if (!matchFound) {
          System.out.println("I don't understand that yet.");
        }


        //text file analysis
      } else if (userInput.equals("2")) {
        System.out.println("Option 2 selected");

        System.out.println("Choose a file:");
        System.out.println("1. wordsList.txt");
        System.out.println("2. responses.txt");

        String filePick = input.nextLine();

        //we don't know which file is chosen yet, so defaults to null
        TextProcessor processor = null;

        //text file options
        if (filePick.equals("1")) {
          processor = new TextProcessor("wordsList.txt");
        } else if (filePick.equals("2")) {
          processor = new TextProcessor("responses.txt");
        } else {
          System.out.println("file doesn't exist");
        }


        /* prints the contents of the text file after it's chosen
          in this, we count the total words.
          */
        if (processor != null) {
          ArrayList<String> words = processor.textToWords();
          System.out.println(processor);
          System.out.println("Total words: " + words.size());
        }

      } else if (userInput.equals("3")) {
        System.out.println("Goodbye!");
        keepRunning = false;

        //makes sure the user chooses only the provided options
      } else {
        System.out.println("\nSorry, I dont understand that.");
        System.out.println("Please choose 1, 2, or 3.");
      }
    }

    input.close();
  }


  //summary of my NLP program
  public void printSummary() {
    System.out.println("\n--- NLP Summary ---");
    System.out.println("This program is a chatbot that answers CS questions.");
    System.out.println("It can also analyze text files.");
  }
}