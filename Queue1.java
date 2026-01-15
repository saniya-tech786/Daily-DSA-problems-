class Queue1 {
   private class Node{
        int data;
        Node next;
    
     Node(int data) {
        this.data=data;
        this.next=null;

    }
}
    private Node front,rear;
    public void offer(int data) {
        Node newNode=new Node(data);

        if(rear==null) {
            front=newNode;
            rear=newNode;
            return;
        }
        rear.next=newNode;
        rear=newNode;

    }
    public void display() {
        if(front==null) {
            System.out.println("Queue is empty");
            return;
        }
        Node temp=front;
        while(temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();

    }

    public int poll() {
        if(front==null) {
            return -1;
        }
        int value=front.data;
        front=front.next;
        if(front==null) {
            rear=null;
        }
        return value;
    }

}
