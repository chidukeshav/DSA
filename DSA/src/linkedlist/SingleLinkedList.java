package linkedlist;

class Node {
	int data;
	Node next;
}

class SLL {
	Node head;
	Node tail;
	int size;

	void create(int v) {
		Node n = new Node();
		n.data = v;
		n.next = null;
		head = tail = n;
		size = 1;
	}

	public void insert(int loc, int v) {
		if (head == null) {
			create(v);
			return;
		}
		Node n = new Node();
		n.data = v;
		// 1st insertion
		if (loc == 0) {
			n.next = head;
			head = n;
		}

		/// insertion last
		///

		else if (loc >= size) {
			n.next = null;
			tail = tail.next = n;
		}

		// insertion midle
		else {
			Node temp = head;
			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;

			}
			n.next = temp.next;
			temp.next = n;

		}
		size++;

	}

	void tarversal() {
		Node t = head;
		System.out.print("Head  ");
		while (t != null) {
			System.out.println(t.data);
			t = t.next;
		}
		System.out.print("tail  ");
	}

}

public class SingleLinkedList {
	public static void main(String[] args) {
		SLL s = new SLL();
		s.create(20);
		s.insert(0, 10);
		s.insert(3, 40);
		s.tarversal();

	}

}
