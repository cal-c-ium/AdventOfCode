import java.lang.classfile.instruction.CharacterRange;
import java.util.Arrays;
import java.util.Scanner;

public class Day2 {
    void main() {
        Scanner scan = new Scanner(System.in);
        IO.println("Enter a path: ");
        String path = scan.next();

        String[] split_path = path.split("");
        int total = 0;

        for (int i = 0; i < split_path.length; i++) {
            try {
                total += get_distance(split_path[i], split_path[i + 1]);
            } catch (IndexOutOfBoundsException e) {
                IO.println("Uh oh, im at the end of my array here..." + e);
                total += get_distance(split_path[i], split_path[i]);
                break;
            }
        }

        IO.println("The total distance is: " + total);
    }

    int get_distance(String current_way,String  next_way) {
        int distance = 0;
        int way_index = 0;
        int next_index = 0;
        String[] orders = {"r", "o", "y", "g","b", "v"};

        for (int i = 0; i < orders.length; i++) {
            if (orders[i].equals(current_way)) {
                way_index = i;
            }
        }
        for (int i = 0; i < orders.length; i++) {
            if (orders[i].equals(next_way)) {
                next_index = i;
            }
        }

        if (next_index > way_index) {
            distance = (next_index + 1) - (way_index + 1);
        } else if (next_index == way_index) {
            distance = 6;
        } else if (next_index < way_index) {
            distance = 5 + (next_index - way_index);
        }

        return distance;
    }
}
