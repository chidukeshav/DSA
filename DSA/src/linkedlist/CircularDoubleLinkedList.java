package linkedlist;

class CDLLNode {
	CDLLNode next;
	CDLLNode prev;
	int data;
}

class CDLL {
	CDLLNode head, tail;
	int size;

	// Creation
	void create(int v) {
		CDLLNode n = new CDLLNode();
		n.data = v;
		n.next = n.prev = n;
		head = tail = n;
		size = 1;
	}

	// insertion
	void insert(int loc, int v) {
		if (head == null) {
			create(v);
			return;
		}
		CDLLNode n = new CDLLNode();
		n.data = v;
		if (loc == 0) {
			n.next = head;
			n.prev = tail;
			head.prev = n;
			head = n;
			tail.next = n;
		} else if (loc >= size) {
			n.next = head;
			n.prev = tail;
			tail.next = n;
			tail = n;
			head.prev = tail;
		} else {
			CDLLNode temp = head;
			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;
			}
			n.next = temp.next;
			n.prev = temp;
			temp.next = n;
			n.next.prev = n;
		}
		size++;
	}

	void traverse() {
		if (head == null) {
			System.out.println("No values");
			return;
		}
		
		CDLLNode t = head;
		System.out.print("head --> ");
		do {
			System.out.print(t.data + " -> ");
			t = t.next;
		} while (t != head);
		System.out.print("tail \n \n ");
	}

	// Search by value
	void search(int v) {
		if (head == null) {
			System.out.println("There is no value");
			return;
		}

		CDLLNode t = head;
		int i = 0;

		do {
			if (t.data == v) {
				System.out.println("The value " + v + " present in " + i + " loc");
				return;
			}
			t = t.next;
			i++;
		} while (t != head);

		System.out.println("The value not found");
	}

	void delete(int loc) {
		if (head == null) {
			System.out.println("There are no values");
			return;
		}
		// only one values
		if (head == tail) {
			System.out.println("the value " + head.data + "is deleted");
			head = tail = null;
			size = 0;
			return;
		}
		// first
		if (loc == 0) {
			System.out.println("the value " + head.data + " is deleted");
			head = head.next;
			head.prev = tail;
			tail.next = head;
			size--;
			return;
		}
		// last
		if (loc == size - 1) {
			System.out.println("the value " + tail.data + " is deleted");
			tail = tail.prev;
			tail.next = head;
			head.prev = tail;
			size--;
			return;
		}
		// middle

		CDLLNode t = head;
		for (int i = 0; i < loc; i++) {
			t = t.next;
		}
		System.out.println("the value " + t.data + " is deleted");
		t.prev.next = t.next;
		t.next.prev = t.prev;
		size--;
	}

}

public class CircularDoubleLinkedList {
	public static void main(String[] args) {
		CDLL c = new CDLL();
		c.create(20);
		c.insert(0, 10);
		c.insert(2, 30);
		c.insert(3,40);
		c.insert(4, 50);
		c.traverse();
		c.delete(2);
	}
}
