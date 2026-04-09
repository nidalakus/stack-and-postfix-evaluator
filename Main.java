public class Main {
    public static void main(String[] arguments) {
        MyStack stack = new MyStack(5);

        System.out.println("Is empty? " + stack.isEmpty());

        stack.push(11);
        stack.push(20);
        stack.push(30);
        stack.display();

        System.out.println("Size: " + stack.size());
        System.out.println("Peek: " + stack.peek());

        stack.pop();
        stack.display();

        System.out.println("Is full? " + stack.isFull());

        stack.push(40);
        stack.push(50);
        stack.push(60);
        stack.display();

        stack.push(70);

    }
}