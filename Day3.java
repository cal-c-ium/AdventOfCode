import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day3 {
    void main() {
        ArrayList<String> rows = get_data();

        ArrayList<String> tree_coordinates = get_coordinates(rows);

        for (String c : tree_coordinates) {
            IO.println(c);
        }
    }

    ArrayList<String> get_data() {
        String file_path = IO.readln("Enter your file path: ");
        File file = new File(file_path);
        ArrayList<String> data = new ArrayList<>();

        try (Scanner fRead = new Scanner(file)) {
            while (fRead.hasNextLine()){
                data.add(fRead.nextLine());
            }
        } catch (FileNotFoundException error) {
            IO.println("File find error.");
            error.printStackTrace();
        }
        return data;
    }

    ArrayList<String> get_coordinates(ArrayList<String> rows) {
        ArrayList<String> coordinates = new ArrayList<>();

        for (int i = 0; i < rows.size(); i++) {
            String[] points = rows.get(i).split("");

            for (int i2 = 0; i2 < points.length; i2++) {
                if (points[i2].equals("#")) {
                    coordinates.add(i + "," + i2);
                }
            }
        }

        return coordinates;
    }
}
