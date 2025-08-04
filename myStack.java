 public class myStack {
    private int[] arr;
    private int top;

    public myStack() {
        arr = new int[1000]; // Stack size
        top = -1; // Stack is initially empty
    }

    // Pushes an element onto the stack
    public void push(int x) {
        if (top < arr.length - 1) {
            top++;
            arr[top] = x;
        } else {
            System.out.println("Stack Overflow"); // optional
        }
    }

    // Pops the top element from the stack
    public int pop() {
        if (top >= 0) {
            int popped = arr[top];
            top--;
            return popped;
        } else {
            System.out.println("Stack Underflow"); // optional
            return -1; // or any error value
        }
    }

 
    public static void main(String[] args) {
        myStack stack = new myStack();

        stack.push(10);
        stack.push(20);
        System.out.println("Popped: " + stack.pop()); // Output: 20
        System.out.println("Popped: " + stack.pop()); // Output: 10
        System.out.println("Popped: " + stack.pop()); // Output: -1 (stack is empty)
    }

 }
    

