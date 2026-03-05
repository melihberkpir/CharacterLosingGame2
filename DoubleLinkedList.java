
package problem2;

public class DoubleLinkedList {
    DoubleNode first;
    DoubleNode last;
    private int size;

    public DoubleLinkedList() {
        first = null;
        last = null;
    }

    public int getSize() {
        return size;
    }
  
    void insertFirst(String newName) {
        DoubleNode newNode= new DoubleNode(newName);
        if (last == null){ // if no node is in the list
            last = newNode;
        } else {
            newNode.next = first;
            first.prev = newNode;
        }
        first = newNode;
        size++;
    }
    public boolean allVisited(){
        DoubleNode tmp = first;
        int count = 0;
        for (int i = 1; i < size; i++) {
            if(tmp.visited == true){
                count++;
            }
            tmp = tmp.next;
        }
        return count == size;
    }
    
    @Override
    public String toString() {
        String s = "";
        DoubleNode tmp = first;
        while (tmp != null) {
            s += tmp.name + "<->";
            tmp = tmp.next;
        }
        s += "Null";
        return s;
    }
}
