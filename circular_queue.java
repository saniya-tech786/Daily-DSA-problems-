class CircularQueueArray {
    int size;
    int[] queue;
    int front,rear;
    CircularQueueArray(int size) 
    {
       this.size=size;
       queue=new int[size];
       front=rear=-1;
    }

    public void enqueue(int data) {
            
    }
}
public class circular_queue {
    public static void main(String[] args) {
        CircularQueueArray queueArray=new CircularQueueArray(6);
    }
    
    
}
