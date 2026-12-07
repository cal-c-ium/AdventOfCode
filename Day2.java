public class Day2 {
    void main() {
        String path = IO.readln("Enter a path: ");
        String[] split_path = path.split("");
        int total = get_distance(split_path);

        IO.println("The total distance is: " + total);
    }

    int get_distance(String[] path) {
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
                }
            } catch (ArrayIndexOutOfBoundsException e) {
               IO.print("");
            }
        }
        return distance;
    }
}
