
package problem2;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String[] allnames = new String[115];
        File file = new File(
                "/Users/melih/NetBeansProjects/DataStructureProject1/src/main/java/problem1/names.txt");
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String name;
            int count = 0;

            while ((name = reader.readLine()) != null) {
                allnames[count] = name;
                count++;
            }
        } catch (IOException e) {
            System.out.println("File reading error: " + e.getMessage());
            return;
        }
         
        
        DoubleLinkedList game = new DoubleLinkedList();

        for (int i = 0; i < 30; i++) {
            int random_number = (int) (Math.random() * 116);
            if (allnames[random_number] != " ") {
                game.insertFirst(allnames[random_number]);
                allnames[random_number] = " ";
            } else {
                i--;
            }
        }        
        
        System.out.print("Enter the message: ");
        String message = input.nextLine();
        input.nextLine();
        System.out.print("Enter the number of hub students: ");
        int hubNum = input.nextInt();
        
        for (int i = hubNum; i >= 1; i--) {// choosing hub students uniquely
            int randhub = (int)(Math.random()*31);
            DoubleNode tmp = game.first;
            for (int j = 1; j < randhub; j++) {
                tmp = tmp.next;
            }
            if(tmp.isHub == true){
                i++;
            }
            else{
                tmp.isHub = true;           
            }
        }
        
        int start = (int)(Math.random()*31);
        
        DoubleNode tmp = game.first;
        for (int i = 1; i <= start; i++) {//choosing starting student
            tmp = tmp.next;
        }
        DoubleNode startingStudent = tmp;
        DoubleNode currentStudent = startingStudent;
        int direction = (int)(Math.random()*2) + 1;// 1= left / 2= right
        
        
        while(game.allVisited() != true){ // starting the game
            int k = (int)(Math.random()*5) + 1;;
            if(direction == 1){
                System.out.println(currentStudent.name + " passes the message " + message + " to the " + k + "th student before.");
                for (int i = 1; i <= k; i++) {
                    currentStudent = currentStudent.prev;
                    if(currentStudent == game.first){
                        System.out.println("End of line. Changing direction.");
                        direction = 2;
                        k -=i;
                        break;
                    }
                    
                }
            }
            if(direction == 2){
                System.out.println(currentStudent.name + " passes the message " + message + " to the " + k + "th student after.");
                for (int i = 1; i <= k; i++) {
                    currentStudent = currentStudent.next;
                    if(currentStudent == game.last){
                        System.out.println("End of line. Changing direction.");
                        direction = 1;
                        k -=i;
                        break;
                    }
                }
            }
            if(direction == 1){
                System.out.println(currentStudent.name + " passes the message " + message + " to the " + k + "th student before.");
                for (int i = 1; i <= k; i++) {
                    currentStudent = currentStudent.prev;
                }
            }
            currentStudent.countCommonLetters(message);
            currentStudent.visited = true;
            
            if(currentStudent.isHub){
                System.out.println("Please enter a new message: ");
                message = input.nextLine();
                if(direction == 1){
                direction = 2;
                }
                else {
                direction = 1;
                }
            }
            
        }
        
        


    
        
        System.out.println("All students have been visited and the game is finished");
        
        System.out.println(game.toString());
    
    
    }
}
