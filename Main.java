import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to Orange Customer Service Chatbot!");
        System.out.println("How can I assist you today?");

        while (true) {
            String userInput = scanner.nextLine()
                      .trim()
                      .replaceAll("\\s+", " ") // replace multiple spaces with single space
                      .toLowerCase();


            // Process user input
            String response = Chatbot.processUserInput(userInput);
            System.out.println(response);

            // Exit condition
            if (userInput.equals("0") || userInput.equals("no")  || userInput.equals("exit")) {
                break;
            }
        }
        scanner.close();
    }
}