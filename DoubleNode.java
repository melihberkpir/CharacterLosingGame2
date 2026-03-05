
package problem2;

public class DoubleNode {
    String name;
    DoubleNode prev;
    DoubleNode next;
    int commonLetters;
    boolean visited;
    boolean isHub;

    public DoubleNode(String name) {
        this.name = name;
        this.commonLetters = 0;
        this.visited = false;
        this.isHub=false;
    }   
    
    
    
    public void countCommonLetters(String message) {
    int count = 0;
    for (int i = 0; i < name.length(); i++) {
        char c = name.charAt(i);
        for (int j = 0; j < message.length(); j++) {
            char m = message.charAt(j);
            if (c == m) {
                count++;
            }
        }
    }
    this.commonLetters+=count;
    }
    
    public boolean isVisited(){
        return visited;
    }
}
