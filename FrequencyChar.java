import java.util.*;

public class FrequencyChar {
    public static void main(String[] args) {
        String str = "programming";
        int max = 0;
        char result = ' ';

        for(char c : str.toCharArray()) {
            int count = 0;
            for(char d : str.toCharArray()) {
                if(c == d) count++;
            }
            if(count > max) {
                max = count;
                result = c;
            }
        }

        System.out.println("Most Frequent: " + result);
    }
}