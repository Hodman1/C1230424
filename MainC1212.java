// import java.util.Scanner;

// public class MainC1212 {
//     public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         ArrayStack<String> stack;

//         System.out.print("Use default size? (1 = yes, 0 = no): ");
//         int choice = input.nextInt();

//         if (choice == 1) {
//             stack = new ArrayStack<>();
//             System.out.println("Created stack with default capacity.");
//         } else {
//             System.out.print("Enter custom stack size: ");
//             int capacity = input.nextInt();
//             stack = new ArrayStack<>(capacity);
//             System.out.println("Created stack with capacity " + capacity);
//         }

//         System.out.print("How many elements do you want to push? ");
//         int num = input.nextInt();
//         input.nextLine(); // clear newline

//         for (int i = 1; i <= num; i++) {
//             System.out.print("Enter element " + i + ": ");
//             String element = input.nextLine();
//             stack.push(element);
//         }

//         int menu;
//         do {
//             System.out.println("\n---- MENU ----");
//             System.out.println("1. Pop");
//             System.out.println("2. Peek");
//             System.out.println("3. Size");
//             System.out.println("4. Display all");
//             System.out.println("5. Push one more");
//             System.out.println("6. Exit");
//             System.out.print("Choose: ");
//             menu = input.nextInt();
//             input.nextLine();

//             switch (menu) {
//                 case 1:
//                     String popped = stack.pop();
//                     if (popped != null)
//                         System.out.println("1 popped: " + popped);
//                     break;
//                 case 2:
//                     String top = stack.peek();
//                     if (top != null)
//                         System.out.println("Top element: " + top);
//                     break;
//                 case 3:
//                     System.out.println("Current stack size: " + stack.Size());
//                     break;
//                 case 4:
//                     stack.displayAll();
//                     break;
//                 case 5:
//                     System.out.print("Enter element to push: ");
//                     String newElement = input.nextLine();
//                     stack.push(newElement);
//                     System.out.println("Element pushed successfully.");
//                     break;
//                 case 6:
//                     System.out.println("Exiting program...");
//                     break;
//                 default:
//                     System.out.println("Invalid choice, try again.");
//             }

//         } while (menu != 6);

//         input.close();
//     }
// }
