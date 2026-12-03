package queueusingstack;

import java.util.LinkedList;
import java.util.Stack;

public class QueueStack {

	Stack<Integer> s1 = new Stack<Integer>();
	Stack<Integer> s2 = new Stack<Integer>();

	void enque(int v) {
		while (!s1.isEmpty()) {
			s2.add(s1.pop());
		}
		s1.add(v);

		while (!s2.isEmpty()) {
			s1.add(s2.pop());
		}
	}

	void peek() {
		if (s1.isEmpty()) {
			System.out.println("there is no element");
		}
		System.out.println(s1.peek());
	}

	void display() {
		System.out.println("**********");
		for (int x : s1) {
			System.out.println(x + " ");
		}
		System.out.println("**************");
	}

	void dequeue() {
		if (s1.isEmpty()) {
			System.out.println("there is no element");
		}
		System.out.println(s1.pop());
	}

	public static void main(String[] args) {
		QueueStack qs = new QueueStack();
		qs.enque(10);
		qs.enque(20);
		qs.enque(30);
		qs.enque(40);
		qs.enque(50);
		qs.display();
		//qs.peek();
		qs.dequeue();
		qs.dequeue();
		qs.enque(60);
		qs.display();
		qs.dequeue();

	}

}
