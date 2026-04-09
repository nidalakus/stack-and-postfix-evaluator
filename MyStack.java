public class MyStack
{
    private int maxSize;
    private int[] stackArray;
    private int top;

    public MyStack(int size) {
        this.maxSize = size;
        this.stackArray = new int[maxSize];
        this.top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == maxSize - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(int data) {
        if(isFull()) {
            System.out.println("Stack is full! Cannot push " + data);
            return;
        }
        stackArray[++top] = data;
        System.out.println("Pushed: " + data);
    }

    public int pop() {
        if(isEmpty()) {
            System.out.println("Stack is empty! Cannot pop");
            return -1;
        }
        int data = stackArray[top--];
        System.out.println("Popped: " + data);
        return data;
    }

    public int peek() {
        if(isEmpty()) {
            System.out.println("Stack is empty! Cannot peek");
            return -1;
        }
        return stackArray[top];
    }

    public void display() {
        for(int i = 0; i <= top; i++) {
            System.out.print(stackArray[i] + " ");
        }
        System.out.println();
    }
}