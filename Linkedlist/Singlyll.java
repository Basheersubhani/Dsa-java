public class Singlyll {
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;
    private int size;
    public Singlyll()
    {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }
    public void insertathead(int data)
    {
        Node newnode = new Node(data);
        if (head == null && tail == null) {
            head = newnode;
            tail = newnode;
        } else {
            newnode.next = head;
            head = newnode;
        }
        size++;
    }
    public void insertattail(int data)
    {
        Node newnode = new Node(data);
        if (head == null && tail == null) {
            head = newnode;
            tail = newnode;
        } else {
            tail.next = newnode;
            tail = newnode;
        }
        size++;
    }
    public void insertatindex(int data,int position)
    {
        Node newNode = new Node(data);
        if (position < 0 || position > size) {
            System.out.println("insertion not possible");
        }
        if (position == 0) {
            insertathead(data);
            return;
        }
        if (position == size) {
            insertattail(data);
            return;
        }
        Node temp = head;
        for (int i = 0; i < position - 1; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        size++;
    }
    public void display()
    {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }
    public static void main(String[] args) {
    Singlyll ll = new Singlyll();
    ll.insertathead(10);
    ll.insertattail(20);
    ll.insertattail(30);
    ll.insertatindex(25, 2);
    ll.display();
    }
}
