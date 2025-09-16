package interviewQuestions;

public class MyLinkedList {
        // Node class
        private static class Node {
            int data;
            Node next;

            Node(int data) {
                this.data = data;
                this.next = null;
            }
        }

        // Head of the list
        private Node head;
        private int size;

        // Add element to the end
        public void add(int data) {
            Node newNode = new Node(data);
            size++;

            if (head == null) {
                head = newNode;
                return;
            }

            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        // Print all elements
        public void printList() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data + " -> ");
                current = current.next;
            }
            System.out.println("null");
        }

        // Get size of the list
        public int getSize() {
            return size;
        }

        // Main method to test
        public static void main(String[] args) {
            MyLinkedList list = new MyLinkedList();
            list.add(10);
            list.add(20);
            list.add(30);

            list.printList(); // Output: 10 -> 20 -> 30 -> null
            System.out.println("Size: " + list.getSize()); // Output: Size: 3
        }
}


