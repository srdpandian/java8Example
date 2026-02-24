package dsa;

public class LinkedList {
	private Node head;
	private Node tail;
	private int length;

	class Node {
		int value;
		Node next;

		public Node(int value) {
			this.value = value;
		}

	}

	public LinkedList(int value) {
		Node newNode = new Node(value);
		head = newNode;
		tail = newNode;
		length = 1;
	}
	// now head and tail focus on same value

	public void printList() {
		Node temp = head;
		while (temp != null) {
			System.out.println(temp.value);
			temp = temp.next;
		}
	}

	public void getTail() {
		System.out.println("tail value  --->"+tail.value);
	}

	public void getHead() {
		System.out.println("head value ---->"+head.value);
	}
	public void getLength() {
		System.out.println("length ---->"+length);
	}
}
