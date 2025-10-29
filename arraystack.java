// import java.util.Arrays;
// public class arraystack<T> {
//     private int top;
//     private static final int default_capacity = 2;
//     private T[] stack;

//     public arraystack() {
//         this(default_capacity);
//     }

//     public arraystack(int capacity) {
//         top = 0;
//         stack = (T[]) new Object[capacity];
//     }

//     public int size() {
//         return top;
//     }

//     public boolean isEmpty() {
//         return top == 0;
//     }

//     public void expand() {  
//         stack = Arrays.copyOf(stack, stack.length * 2);
//     }

//     public void push(T element) {
//         if (size() == stack.length) {
//             expand();
//         }
//         stack[top] = element;
//         top++;
//     }

//     public T pop() {
//         if (isEmpty()) {
//             System.out.println("Stack is empty");
//             return null;
//         }
//         top--;
//         T element = stack[top];
//         stack[top] = null;
//         return element;
//     }

//     public T peek() {
//         if (isEmpty()) {
//             System.out.println("Stack is empty");
//             return null;
//         }
//         return stack[top - 1];
//     }

//     public int search(T element) {
//         for (int i = 0; i < top; i++) {
//             if (stack[i].equals(element)) {
//                 return i;
//             }
//         }
//         return -1;
//     }
// }