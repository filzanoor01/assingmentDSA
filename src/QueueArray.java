class QueueArray{
    int arr[];
    int size;
    int front;
    int rear;

    public QueueArray(int capacity) {
       arr =new int[capacity];
       front= 0;
       rear =-1;
       size =0;
    }
    public void enqueue(int value){
        if(size==arr.length){
           resize();
        }
        rear = (rear + 1) % arr.length; // circular queue logic
        arr[rear] = value;
        size++;
        System.out.println(value+" enqueued");
    }
    void resize(){
        int newcapacity= arr.length*2;
        int[] newArr=new int[newcapacity];
        for (int i = 0; i < size; i++) {
            newArr[i] = arr[(front + i) % arr.length];
        }

        arr = newArr;
        front = 0;
        rear = size - 1;

        System.out.println("Array resized to capacity: " + newcapacity);
    }
    int dequeue(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        int value = arr[front];
        front = (front + 1) % arr.length;
        size--;
        System.out.println(value + " dequeued");
        return value;
    }
    int peek() {
        if (size == 0) {
            System.out.println("queue is empty");
            return -1;
        }
       return arr[front];
    }
    public int display() {
        if (size == 0) {
            System.out.println("queue is empty");
            return -1;
        }
        System.out.println("queue:");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[(front + i) % arr.length] + " ");
        }
        System.out.println();
        return 0;
    }
    public int findminimun(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        int min= arr[front];
        for(int i=0;i<size;i++){
            if(arr[(front + i) % arr.length] < min) {
                min = arr[(front + i) % arr.length];
            }
        }
        System.out.println("minimum element"+min);
            return 0;
    }
    public int findmax(){
        if(size==0){
            System.out.println("queue is empty");
            return -1;
        }
        int max=arr[front];
        for(int i=0; i<size;i++){
            if(arr[(front+i)% arr.length]>max){
                max=arr[(front +i)% arr.length];
            }
        }
        System.out.println("maximum element"+max);
        return 0;
    }
    public static void main(String[] args){
        QueueArray q = new QueueArray(3);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        q.display();
        q.dequeue();
        q.display();
        q.findmax();
        q.findminimun();
        System.out.println("Front element: " + q.peek());

    }
}
