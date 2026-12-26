
public class QueueOperation {
    int queue[] = new int[5];
    int front = 0;
    int rear = -1;
    void insert(int data) {
        if (rear == 4) {
            System.out.println("Queue is Full");
        } else {
            rear++;
            queue[rear] = data;
            System.out.println(data + " Inserted");
        }
    }
    void delete() {

        if (front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println(queue[front] + " Deleted");
            front++;
        }
    }
    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.println("Queue Elements:");

            for (int i = front; i <= rear; i++) {
                System.out.print(queue[i] + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {
        QueueOperation q = new QueueOperation();

        q.insert(10);
        q.insert(20);
        q.insert(30);
        q.display();
        q.delete();
        q.display();
    }
}
