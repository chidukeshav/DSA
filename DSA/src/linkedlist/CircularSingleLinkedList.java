package linkedlist;

class node {
	int data;
	node next;
}

class CSLL {
	node head;
	node tail;
	int size;

	void createion(int v) {
		node n = new node();
		n.data = v;
		n.next = n;
		head = tail = n;
		size = 1;
	}

	// insertion
	void insert(int loc, int v) {
		if (head == null) {
			createion(v);
			return;

		}
		node n = new node();
		n.data = v;

		// insertion at first
		if (loc == 0) {
			n.next = head;
			head = n;
			tail.next = head;

		}

		// insertion at last
		else if (loc == size) {
			n.next = head;
			tail = tail.next = n;

		}

		// insertion at middle
		else {
			node temp = head;
			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;
			}

			n.next = temp.next;
			temp.next = n;

		}
		size++;

	}

	void traversal() {
		if (head == null) {
			System.out.println("There is no values");
			return;

		}
		node t = head;
		System.out.print("head->");

		do {
			System.out.print(t.data + "-");
			t = t.next;

		} while (t != head);
	}

	void search(int v) {
		if (head == null) {
			System.out.println("there is no values");
			return;

		}
		node t = head;
		int i = 0;
		do {
			if (t.data == v) {
				System.out.print("The value is in " + i + "place");
				return;

			}
			t = t.next;
			i++;
		} while (t != head);
	}

}

public class CircularSingleLinkedList {
	public static void main(String[] args) {
		CSLL csll = new CSLL();
		csll.createion(20);
		csll.insert(0, 10);
		csll.insert(1, 30);
		csll.insert(3, 40);
		csll.traversal();

	}
}
