class Zigzag {

  // Node class
  static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  // head
  Node head;

  // add function
  public void add(int data) {
    Node newNode = new Node(data);
    if (head == null) {
      head = newNode;
      return;
    }
    Node temp = head;
    while (temp.next != null) {
      temp = temp.next;
    }
    temp.next = newNode;
  }

  // print function
  public void print() {
    Node temp = head;
    while (temp != null) {
      System.out.print(temp.data + " -> ");
      temp = temp.next;
    }
    System.out.println("null");
  }

  public void zigZag() {
    if (head == null || head.next == null) return;

    // find mid
    Node slow = head;
    Node fast = head.next;
    while (fast != null && fast.next != null) {
      slow = slow.next;
      fast = fast.next.next;
    }

    Node mid = slow;

    // reverse 2nd half
    Node curr = mid.next;
    mid.next = null;
    Node prev = null;

    while (curr != null) {
      Node next = curr.next;
      curr.next = prev;
      prev = curr;
      curr = next;
    }

    // merge zigzag
    Node left = head;
    Node right = prev;

    while (left != null && right != null) {
      Node nextLeft = left.next;
      Node nextRight = right.next;

      left.next = right;
      right.next = nextLeft;

      left = nextLeft;
      right = nextRight;
    }
  }

  public static void main(String[] args) {

    Zigzag list = new Zigzag();   // ✅ FIX HERE

    list.add(3);
    list.add(5);
    list.add(7);
    list.add(9);
    list.add(11);
    list.add(13);
    list.add(15);

    list.print();

    list.zigZag();

    list.print();
  }
}