public class Tester {


        public static void main(String[] args) {
            // Create a stack of integers
            ArrayStack<Integer> stack = new ArrayStack<>();

            // Push elements
            stack.push(10);
            stack.push(20);
            stack.push(30);

            // Display all elements
            stack.display();

            // Peek at the top element
            System.out.println("Top element: " + stack.peek());

            // Pop an element
            System.out.println("Popped element: " + stack.pop());

            // Display again after popping
            stack.display();

            // Check size
            System.out.println("Current stack size: " + stack.size());

            // Check if empty
            System.out.println("Is stack empty? " + stack.isEmpty());
        }
    }


