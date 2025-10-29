public class main {
    public static void main(String[] args) {
        Araystack<Integer> stack = new Araystack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element peek: " + stack.peek());
        System.out.println("Pop element: " + stack.pop());
        System.out.println("Current top: " + stack.peek());
        System.out.println("Size: " + stack.size());
        System.out.println("Is empty? " + stack.isEmpty());

        Integer element = stack.pop();
        System.out.println("Another popped element: " + element);

        stack.push(40);
        stack.push(50);
        int pos = stack.search(40);
        if (pos != -1) {
            System.out.println("Element 40 found at index: " + pos);
        } else {
            System.out.println("Element 40 not found");
        }
    }
}