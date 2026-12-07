import java.util.ArrayList;

public class Day2 {
    void main() {
        String path = IO.readln("Enter a path: ");
        String[] split_path = path.split("");
        int total = get_distanceP1(split_path);

        IO.println("The total distance is: " + total);

        //puzzle 2 code

        String path2 = IO.readln("Enter a path: ");
        String[] split_path2 = path2.split("");
        ArrayList<String> reordered_path = sort_path(split_path2);
        String[] re_path_ar = (String[]) reordered_path.toArray();
        total = get_distanceP1(re_path_ar);
        IO.println("The total of the reordered path is: " + total);
    }

    int get_distanceP1(String[] path) {
        int distance = 0;
        int pos = 0;
        String[] order = {"r", "o", "y", "g","b", "v"};

        for (int i = 0; i < path.length; i++) {
            distance += 1;
            pos = (pos + 1) % order.length;
            //this gets stuck in an infinite loop
            try {
                while (!order[pos].equals(path[i])) {
                    pos = (pos + 1) % order.length;
                    distance += 1;
                    IO.println(pos + " " + distance + " " + order[pos] + " " + path[i]);
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                IO.print("");
            }
        }
        return distance;
    }

    ArrayList<String> sort_path(String[] path) {
        String[] order = {"r", "o", "y", "g","b", "v"};
        int[] amount = {0,0,0,0,0,0};
        int good_index = 0;
        ArrayList<String> new_path = new ArrayList<>();

        for (int i = 0; i < path.length; i++) {
            for (int i2 = 0; i2 < order.length; i2++) {
                if (path[i].equals(order[i2])) {
                    good_index = i2;
                }
            }
            amount[good_index] += 1;
        }

        

        return new_path;
    }
}
