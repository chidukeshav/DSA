package trees;

class Node {
	int data;
	Node left, right;

	Node(int data) {
		this.data = data;
	}
}

class Traversal {

	public static void PreOrder(Node root) {
		if (root == null) {
			return;

		}
		System.out.print(root.data + " ");
		PreOrder(root.left);
		PreOrder(root.right);
	}

	public static void InOrder(Node root) {
		if (root == null) {
			return;

		}
		InOrder(root.left);
		System.out.print(root.data+" ");
		InOrder(root.right);
	}

	public static void PostOrder(Node root) {
		if (root == null) {
			return;
		}
		PostOrder(root.left);
		PostOrder(root.right);
		System.out.print(root.data+" ");
	}
}

public class Binarytree {
	public static void main(String[] args) {
		Node n = new Node(1);
		n.left = new Node(2);
		n.right = new Node(3);
		n.left.left = new Node(4);
		n.left.right = new Node(5);
		n.right.left = new Node(6);
		n.right.right = new Node(7);
		Traversal t = new Traversal();
		t.PreOrder(n);
		System.out.println();
		t.InOrder(n);
		System.out.println();
		t.PostOrder(n);
	}
}
