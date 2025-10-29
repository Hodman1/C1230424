import java.util.Scanner;
import java.util.Stack;
public class ArrayStack {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Stack<String> stack = new Stack<>();
        System.out.print("use difault size? (1 = haa, 0 = maya): ");
        int def = input.nextInt();
        input.nextLine();

        int choice;

        do {
            System.out.println("\n=== STACK OPERATIONS MENU ===");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Size");
            System.out.println("5. Display");
            System.out.println("6. Search");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter element to push: ");
                    String element = input.nextLine();
                    stack.push(element);
                    System.out.println(element + " pushed to stack.");
                    break;

                case 2:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty! Nothing to pop.");
                    } else {
                        String popped = stack.pop();
                        System.out.println(popped + " popped from stack.");
                    }
                    break;

                case 3:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty!");
                    } else {
                        System.out.println("Top element is: " + stack.peek());
                    }
                    break;

                case 4:
                    System.out.println("Stack size: " + stack.size());
                    break;

                case 5:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty!");
                    } else {
                        System.out.println("Stack elements: " + stack);
                    }
                    break;

                case 6:
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty!");
                    } else {
                        System.out.print("Enter element to search: ");
                        String search = input.nextLine();
                        int position = stack.search(search);
                        if (position == -1) {
                            System.out.println(search + " not found in stack.");
                        } else {
                            System.out.println(search + " found at position " + position + " from top.");
                        }
                    }
                    break;

                case 7:
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 7);

        input.close();
    }
}