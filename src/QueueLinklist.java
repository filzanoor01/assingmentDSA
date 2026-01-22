public class QueueLinklist {
    class Node{
        int data;
       Node next;

        public Node(int data){
            this.next = null;
            this.data = data;
        }
    }

        Node front=null;
        Node rear=null;

    void enqueue(int value) {
        Node newNode = new Node(value);

        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        System.out.println(value + " enqueued");
    }
        int dequeue() {
            if (front == null) {
                System.out.println("Queue is empty");
                return -1;
            }

            int value = front.data;
            front = front.next;

            if (front == null) { // queue empty after dequeue
                rear = null;
            }

            System.out.println(value + " dequeued");
            return value;
        }

        int peek(){
            if (front == null) {
                System.out.println("Queue is empty");
                return -1;
            }
            return front.data;
        }
    int findMinimum() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int min = front.data;
        Node temp = front;

        while (temp != null) {
            if (temp.data < min) {
                min = temp.data;
            }
            temp = temp.next;
        }
        System.out.println("minimum "+min);
        return min;
    }
    int findMaximum() {
        if (front == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int max = front.data;
        Node temp = front;

        while (temp != null) {
            if (temp.data > max) {
                max = temp.data;
            }
            temp = temp.next;
        }
        System.out.println("maximum "+max);
        return max;
    }
    void display() {
        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node temp = front;
        System.out.print("Queue: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args){
        QueueLinklist queue= new QueueLinklist();
         queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.display();
        queue.dequeue();
        queue.findMaximum();
        queue.findMinimum();
        System.out.println("peek is "+queue.peek());
}}
