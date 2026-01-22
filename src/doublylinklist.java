class doublylinklist{
    class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
            prev = null;
            next = null;
        }
    }
    Node head=null;
    Node tail=null;

    void insertatbeigning (int data){
        Node newnode=new Node(data);

        if(head==null){
            head=tail=newnode;
        }else{
            newnode.next=head;
            head.prev=newnode;
            head= newnode;
        }
    }
    void insertatend (int data){
        Node newnode=new Node(data);

        if(tail==null){
            head=tail=newnode;
        }else{
            tail.next=newnode;
            newnode.prev=tail;
            tail=newnode;
        }
    }
    void displayfarward(){
        Node temp = head;
        System.out.println("forward:");
        while(temp!=null){
            System.out.println(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    void displaybackward(){
        Node temp=tail;
        System.out.println("backward:");
        while (temp != null) {
            System.out.println(temp.data+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    void deleteatfirst(){
        if(head==null) {
            return;
        } else if (head==tail){
            head=tail=null;
        }else {
            head=head.next;
            head.prev=null;
        }
    }
    void deleteatlast (){
        if(tail==null){
            return;
        } else if (head==tail) {
            head=tail=null;
        }
        else{
            tail=tail.prev;
            tail.next=null;
        }
    }
    void deleteByValue(int value) {
        Node temp = head;

        while (temp != null) {
            if (temp.data == value) {

                if (temp == head) {
                    deleteatfirst();
                } else if (temp == tail) {
                    deleteatlast();
                } else {
                    temp.prev.next = temp.next;
                    temp.next.prev = temp.prev;
                }
                return;
            }
            temp = temp.next;
        }
        System.out.println("Value not found: " + value);
    }
    void deleteBeforeValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.prev == null) {
            System.out.println("No node exists before " + value);
            return;
        }

        Node toDelete = temp.prev;

        if (toDelete == head) {
            deleteatfirst();
        } else {
            toDelete.prev.next = temp;
            temp.prev = toDelete.prev;
        }
    }
    void deleteAfterValue(int value) {
        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("No node exists after " + value);
            return;
        }

        Node toDelete = temp.next;

        if (toDelete == tail) {
            deleteatlast();
        } else {
            temp.next = toDelete.next;
            toDelete.next.prev = temp;
        }
    }
    void findmin(){
        if(head==null){
            return;}
        int min=head.data;
        Node temp=head;

        while(temp!=null) {
            if (temp.data < min) {
                min = temp.data;
            }
            temp = temp.next;
        }
        System.out.println("minimun value: " + min);

    }
    void findmax(){
        if(head==null){
            return;
        }int max=head.data;
        Node temp=head;

        while(temp!=null){
            if(temp.data>max){
                max=temp.data;
            }
            temp=temp.next;}
        System.out.println("maximum valve :"+max);

    }
    public static void main(String[] args) {

        doublylinklist dll = new doublylinklist();
        dll.insertatbeigning(10);
        dll.insertatbeigning(20);
        dll.insertatend(30);
        dll.insertatend(40);
        dll.insertatend(5);
        dll.insertatend(50);
        dll.displayfarward();
        dll.displaybackward();
        dll.deleteatfirst();
        dll.displayfarward();
        dll.deleteatlast();
        dll.displayfarward();
        System.out.println("delete by value 20");
        dll.deleteByValue(20);
        dll.deleteBeforeValue(30);
        dll.deleteAfterValue(20);
        dll.displayfarward();
        dll.findmin();
        dll.findmax();
    }
}
