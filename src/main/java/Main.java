import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws Exception {

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("=== Windows Command Assistant ===");
            System.out.println("Describe what you want to do:");

            String prompt = scanner.nextLine();

            if (prompt.isBlank()) {
                System.out.println("Please enter a request.");
                return;
            }

            WindowsCommandAssistant.CommandResult result = WindowsCommandAssistant.generateCommand(prompt);

            if (result == null) {
                return;
            }

            System.out.println("\n=== Generated Command ===");
            System.out.println("PowerShell:");
            System.out.println(result.command());
            System.out.println("\nExplanation:");
            System.out.println(result.explanation());
            System.out.println("\nRisk level: " + result.risk());
            System.out.println("\nThis command has not been executed.");

            System.out.println("Would you like to execute the generated command? [y/n]: ");
            String execute = scanner.nextLine();

            if(execute.equals("y")) {
                WindowsCommandAssistant.executeCommand(result.command());
            }
            else{
                System.out.println("Alrighty");
            }
        }
    }
}



