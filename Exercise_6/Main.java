package Exercise_6;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<String> playList = new Stack<>();
        playList.push("Song A");
        playList.push("Song B");
        playList.push("Song C");
        
        System.out.println("The song at the top is "  + playList.peek());
        System.out.println("The song that was taken away is " + playList.pop());
        System.out.println("Now the song at the top is " + playList.peek());
    }
}
