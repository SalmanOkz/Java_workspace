import java.util.EmptyStackException;
import java.util.*;

public class Stack {
	
	public static void main(String[] args){
	Stack stack = new Stack();

    stack.push(10);
    stack.push(20);
    stack.push(30);

    System.out.println("Top element of the stack: " + stack.peek());

    stack.pop();
    stack.pop();

    System.out.println("Is the stack empty? " + stack.isEmpty());

    stack.pop(); // This will r

	}

	private String isEmpty() {
		// TODO Auto-generated method stub
		return null;
	}

	private void pop() {
	
		
	}

	private String peek() {
		// TODO Auto-generated method stub
		return null;
	}

	private void push(int i) {
		// TODO Auto-generated method stub
		
	}

}
