
package linkedlist;

class Tode {
	int data;
	Tode next;
}

class CSLL {
	Tode head;
	Tode tail;
	int size;

	void create(int v) {
		Tode n = new Tode();
		n.data = v;
		n.next = n;
		head = tail = n;
		size = 1;
	}

	// Insertion
	void insert(int loc, int v) {
		if (head == null) {
			create(v);
			return;
		}

		Tode n = new Tode();
		n.data = v;

		// Insertion at first
		if (loc == 0) {
			n.next = head;
			head = n;
			tail.next = head;
		}

		// Insertion at last
		else if (loc >= size) {
			n.next = head;
			tail.next = n;
			tail = n;
		}

		// Insertion at middle
		else {
			Tode temp = head;

			for (int i = 0; i < loc - 1; i++) {
				temp = temp.next;
			}

			n.next = temp.next;
			temp.next = n;
		}
		size++;
	}

	void traverse() {
		Tode t = head;
		System.out.print("head --> ");
//		 do{
//			System.out.print(t.data + " -> ");
//			t = t.next;
//		}while (t != head);

		for (int i = 0; i < size; i++) {
			System.out.print(t.data + " -> ");
			t = t.next;
		}
		System.out.print("tail -> head \n");
	}

	// Search by value
	void search(int v) {
		if (head == null) {
			System.out.println("There is no value");
			return;
		}

		Tode t = head;
		int i = 0;

		do {
			if (t.data == v) {
				System.out.println("The value present in " + i + " loc");
				return;
			}
			t = t.next;
			i++;
		} while (t != head);

		System.out.println("The value not found");
	}
	

}


public class CircularSingleLinkedList {
	public static void main(String[] args) {
		CSLL s = new CSLL();
		s.create(10);
		s.insert(1, 20);
		s.insert(0, 9);
		s.insert(3, 40);
		s.insert(2, 30);
		s.traverse();
		s.search(30);

	}
}
