package linkedlist;

class DLLNode {
	DLLNode next;
	DLLNode prev;
	int data;
}

class DLL {
	DLLNode head, tail;
	int size;

	// Creation
	void create(int v) {
		DLLNode n = new DLLNode();
		n.data = v;
		n.next = n.prev = null;
		head = tail = n;
		size = 1;
	}

	// insertion
	void insert(int loc, int v) {
		if (head == null) {
			create(v);
			return;
		}
		DLLNode n = new DLLNode();
		n.data = v;
		if (loc == 0) {
			n.next = head;
			n.prev = null;
			head.prev = n;
			head = n;
		} else if (loc >= size) {
			n.next = null;
			n.prev = tail;
			tail.next = n;
			tail = n;
		} else {
			DLLNode temp = head;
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
		DLLNode t = head;
		System.out.print("head --> ");
		while (t != null) {
			System.out.print(t.data + " -> ");
			t = t.next;
		}
		System.out.print("tail \n");
	}

	void revtraverse() {
		if (tail == null) {
			System.out.println("No values");
			return;
		}
		DLLNode t = tail;
		System.out.print("head <-- ");
		while (t != null) {
			System.out.print(t.data + " <- ");
			t = t.prev;
		}
		System.out.print("tail \n");
	}

	void middle() {
		DLLNode slow = head;
		DLLNode fast = head; // head.next for 1st middle in even

		while (fast != null && fast.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		System.out.println("The middle node is " + slow.data);
	}

	// Search by value
	void search(int v) {
		if (head == null) {
			System.out.println("There is no value");
			return;
		}

		DLLNode t = head;
		int i = 0;

		while (t != null) {
			if (t.data == v) {
				System.out.println("The value present in " + i + " loc");
				return;
			}
			t = t.next;
			i++;
		}

		System.out.println("The value not found");
	}
	
	
	
	//deletion
	void delete(int loc) {
		
		if(head==tail) {
			head=tail=null;
			size=0;
			return;
		}
		if(loc<0 || loc>=size) {
			System.out.println("invalid index");
			return;
		}
		
		//deletion at first
		if(loc==0) {
			head=head.next;
			head.prev=null;;
			return;
			
		}
		
		//deletion at last
		if(loc==size-1) {
			tail=tail.prev;
			tail.next=null;
			size--;
			return;
		}
		
		//deleteion at specific loc
		DLLNode temp=head;
		for(int i=0;i<loc;i++) {
			temp=temp.next;
			
		}
		temp.prev.next=temp.next;
		temp.next.prev=temp.prev;
		size--;
	}

}

public class DoubleLinkedlist {
	public static void main(String[] args) {
		DLL d = new DLL();
		d.create(20);
		d.traverse();
		d.insert(0, 10); // first
		d.traverse();
		d.insert(2, 30);
		d.traverse();
		d.insert(4, 50); // last
		d.traverse();
		d.insert(3, 40); // midlle
		d.traverse();
		d.revtraverse();
		d.middle();
		d.search(20);
		System.out.println("**********************");
		d.delete(0);
		d.traverse();
		d.delete(3);
		//d.search(50);
		d.traverse();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}
