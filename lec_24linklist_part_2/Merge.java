import java.util.*;

class Merge {

  // Node class
  static class Node {
    int data;
    Node next;

    Node(int data) {
      this.data = data;
      this.next = null;
    }
  }

  // LinkedList class
  static class LinkedList {
    Node head;
    Node tail;

    void addLast(int data) {
      Node newNode = new Node(data);

      if (head == null) {
        head = tail = newNode;
        return;
      }

      tail.next = newNode;
      tail = newNode;
    }

    void print() {
      Node temp = head;
      while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
      }
      System.out.println("null");
    }
  }

  private Node findMid(Node head){
    Node slow=head;
    Node fast=head.next;
    while(fast!=null && fast.next!=null){
      slow=slow.next;
      fast=fast.next.next;
    }
    return slow;
  }

  private Node merge(Node head1, Node head2){
    Node mergedLL=new Node(-1);
    Node temp=mergedLL;

    while(head1!=null && head2!=null){
      if(head1.data<=head2.data){
        temp.next=head1;
        head1=head1.next;
      } else {
        temp.next=head2;
        head2=head2.next;
      }
      temp=temp.next;
    }

    while(head1!=null){
      temp.next=head1;
      head1=head1.next;
      temp=temp.next;
    }

    while(head2!=null){
      temp.next=head2;
      head2=head2.next;
      temp=temp.next;
    }

    return mergedLL.next;
  }

  public Node mergeSort(Node head){
    if(head==null || head.next==null){
      return head;
    }

    Node mid = findMid(head);

    Node rightHead=mid.next;
    mid.next=null;

    Node newLeft=mergeSort(head);
    Node newRight=mergeSort(rightHead);

    return merge(newLeft,newRight);
  }

  public static void main(String[] args) {
    Merge obj = new Merge();
    LinkedList list = new LinkedList();

    list.addLast(5);
    list.addLast(3);
    list.addLast(1);
    list.addLast(4);
    list.addLast(2);

    list.print();

    list.head = obj.mergeSort(list.head);

    list.print();
  }
}