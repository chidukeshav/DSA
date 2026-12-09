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

	// search by value
	void search(int v) {
		if (head == null) {
			System.out.println("There are no value");
			return;
		}
		Node t = head;
		int i = 0;
		while (t != null) {
			if (t.data == v) {
				System.out.println("the value is present in" + i + "loc");
				return;
			}

			t = t.next;
			i++;
		}
		System.out.println("the value is not found");
	}

	// deletion
	void delete(int loc) {
		if (head == null) {
			System.out.println("the are no value");
			return;

		}
		if (head == tail) {
			head = tail = null;
			size = 0;
			return;
		}
		if (loc == 0) {
			head = head.next;
			size--;
			return;
		}
		if (loc == size - 1) {
			Node temp = head;
			while (temp.next != tail) {
				temp = temp.next;
			}
			temp.next = null;
			tail = temp;
			size--;
			return;
		}
		Node t = head;
		for (int i = 0; i < loc - 1; i++) {
			t = t.next;
		}
		t.next = t.next.next;
		size--;
	}

	// find midle element sll
	void middle() {
		Node slow = head;
		Node fast = head;
		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}
		System.out.println("The middle value is" + slow.data);
	}

	// reverse linked list

	void reverse() {
		Node prev = null, next = null, cur = head;
		tail = head;
		while (cur != null) {
			next = cur.next;
			cur.next = prev;
			prev = cur;
			cur = next;

		}
		head = prev;

	}

}

public class SingleLinkedList {
	public static void main(String[] args) {
		SLL s = new SLL();
		s.create(20);
		s.insert(0, 10);
		s.insert(3, 40);
		s.tarversal();
		s.search(2);
		s.delete(0);
		s.tarversal();
		s.reverse();
		s.tarversal();

	}

}
