import org.w3c.dom.html.HTMLBodyElement;

public class Linked {
    private class Node{
        private int data;
        private Node next;
        Node(int value) {
            this.data = value;
            this.next = null;
        }
    }
    private Node head;
    private Node tail;
    public boolean isEmpty(){
        return head == null;
    }
    public void add(int value){
        Node n1 = new Node(value);
        if(isEmpty()){
            head = n1;
            tail = n1;
            return;
        }
        tail.next = n1;
        tail = tail.next;
    }
    public int[] toArray(){
        Node curr = head;
        int ind = 0;
        int []arr = new int[size()];
        while(curr != null){
            arr[ind++] = curr.data;
            curr = curr.next;
        }
        return arr;
    }
    public int size(){
        int count = 0;
        Node curr = head;
        while(curr != null){
            count++;
            curr = curr.next;
        }
        return count;
    }
    public void addfirst(int value){
        Node n1 = new Node(value);
        if(isEmpty()) {
            head = n1;
            tail = n1;
            return;
        }
        n1.next = head;
        head = n1;
    }
    public void addAt(int index, int value){
        Node n1 = new Node(value);
        int ind = 1;
        Node pre = head;
        Node curr = head.next;
        while(curr != null){
            if(index == ind){
                pre.next = n1;
                n1.next = curr;
            }
            ind++;
            pre = curr;
            curr = curr.next;
        }


    }
    public void deleteAtIndex(int index) {

        if(head == null){
            return;
        }
        if(head == tail && index == 0){
            tail = head = null;
            return;
        }
        if(index == 0){
            Node temp = head.next;
            head.next = null;
            head = temp;
            return;
        }
        int ind = 1;
        Node curr = head.next;
        Node prev = head;
        while(curr != null){
            if(ind==index){
                prev.next = curr.next;
                if(curr == tail){
                    tail = prev;
                }
                curr.next = null;
                return;
            }
            ind++;
            prev = curr;
            curr = curr.next;
        }
    }
    public Node reverseList() {
        Node prev = null;
        Node next = null;
        Node curr = head;
        while(curr != null){
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

    return head;
    }
    public int get(int index) {

        int ind = 0;
        Node curr = head;
        while(curr != null){
            if(ind == index){
                return curr.data;
            }
            ind++;
            curr = curr.next;
        }
        return -1;
    }
    public int middleNode() {
        Node slow = head;
        Node fast = head;
        while(fast != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }
    public Node remove(int val){
        while(head.data == val){
            Node temp = head.next;
            head.next = null;
            head = temp;
        }
        Node curr = head.next;
        Node prev = head;
        while(curr != null){
            if(curr.data == val){
                prev.next = curr.next;
                curr.next = null;
            }
            prev = prev.next;
            curr = curr.next;
        }
        return curr;
    }


}

class Main1 {
    public static void main(String[] args){
        Linked list = new Linked();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        System.out.println(list.size());
        int res[] = list.toArray();
        for(int i=0;i<res.length;i++) {
            System.out.print(res[i] + " ");
        }
        System.out.println();
        /*list.addAt(1,60);
        int res1[] = list.toArray();
        for(int i=0;i<res1.length;i++){
            System.out.print(res1[i]+" ");
        }
        System.out.println();
        list.deleteAtIndex(2);
        int res2[] = list.toArray();
        for(int i=0;i<res2.length;i++){
            System.out.print(res2[i]+" ");
        }
        System.out.println();
        list.reverseList();
        int res3[] = list.toArray();
        for(int i=0;i<res3.length;i++){
            System.out.print(res3[i]+" ");
        }*/
        //System.out.println(list.middleNode());
        list.remove(10);
        int res1[] = list.toArray();
        for(int i=0;i<res1.length;i++) {
            System.out.print(res1[i] + " ");
        }
    }
}
