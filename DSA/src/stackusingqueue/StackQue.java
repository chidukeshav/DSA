package stackusingqueue;

import java.util.LinkedList;
import java.util.Queue;

public class StackQue {
	Queue<Integer>q1=new LinkedList<Integer>();
	Queue<Integer>q2=new LinkedList<Integer>();
	
	void push(int v) {
		while(!q1.isEmpty()) {
			q2.add(q1.poll());
		}
		q1.add(v);
		
		while(!q2.isEmpty()) {
			q1.add(q2.poll());
		}
	}
	void peek() {
		if(q1.isEmpty()) {
			System.out.println("there is no element");
		}
		System.out.println(q1.peek());
	}
	void display() {
		System.out.println("**********");
		for(int x:q1) {
			System.out.println(x+ " ");
		}
		System.out.println("**************");
	}
	void pop() {
		if(q1.isEmpty()) {
			System.out.println("There is no element");
		}
		System.out.println(q1.poll());
	}
	public static void main(String[] args) {
		StackQue st= new StackQue();
		st.push(10);
		st.push(20);
		st.push(30);
		st.push(40);
		st.push(50);
		st.display();
		//st.peek();
		st.pop();
		st.pop();
		st.display();
		
	}

}
