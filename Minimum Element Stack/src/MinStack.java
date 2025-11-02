public class MinStack {
    public Node head;
    public Node minHead;

    public MinStack(){
        this.head = null;
        this.minHead = null;
    }
    public void push(int data){
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;

        System.out.println(newNode.data);
        if(minHead == null || data <= minHead.data){
            Node newMinNode = new Node(data);
            newMinNode.next = minHead;
            minHead = newMinNode;
        }
    }
    public int pop(){
        if(head == null){
            throw new IllegalStateException("ERROR Stack is empty.");
        }
        int temp = head.data;
        head = head.next;
        if(temp == minHead.data && minHead != null){
            minHead = minHead.next;
        }
        System.out.println("The top eleman is deleted. Top eleman is: " + temp);
        return temp;
    }
    public int getMin(){
        if(minHead == null){
            throw new IllegalStateException("ERROR Stack is empty.");
        }
        return minHead.data;
    }
    public void printList(){
        if(head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        System.out.println();


    }


}
