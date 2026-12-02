import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1P2 {
    void main() {
        ArrayList<Integer> nums = getNums();

        int[] bottom_nums = count_nums(nums);
        IO.println(bottom_nums);
        IO.println("[...Counting nums...]");
        int final_num = calc_nums(bottom_nums);
        IO.println(final_num);
    }

    int calc_nums(int[] nums) {
        return nums[0]*nums[1]*nums[2];
    }

    ArrayList<Integer> getNums() {
        File file = new File("/home/cal-c-ium/IdeaProjects/Advent of Code/out/production/Advent of Code/input2.txt");
        ArrayList<Integer> num_list = new ArrayList<>();

        try (Scanner fRead = new Scanner(file)) {
            while (fRead.hasNextLine()){
                num_list.add(Integer.parseInt(fRead.nextLine()));
            }
        } catch (FileNotFoundException error) {
            IO.println("File find error.");
            error.printStackTrace();
        }
        return num_list;
    }

    int[] count_nums(ArrayList<Integer> num_list) {
        int length = num_list.size();
        int current_num;
        ArrayList<Integer> rep_nums = new ArrayList<>();
        ArrayList<Integer> occurences = new ArrayList<>();

        for (int i = 0; i<length; i++) {
            current_num = num_list.get(i);
            boolean checker = check_in_list(rep_nums, current_num);

            if (checker == false) {
                rep_nums.add(current_num);
                int count = 0;
                for (int i2 = 0; i2<length; i2++) {
                    if (current_num == num_list.get(i2)) {
                        count += 1;
                    }
                }
                occurences.add(count);
            }
        }

        return find_bottom_3(rep_nums, occurences);
    }

    int[] find_bottom_3(ArrayList<Integer> rep_nums, ArrayList<Integer> occurrences) {
        int[] top_3_num = new int[3];
        int[] top_3_index = new int[3];
        int current_num_count = 0;

        //fixes given the first data is the largest. Remove if your first number is not your smallest. This can DEFINITELY be done better.
        top_3_index[0] = 1;
        top_3_index[1] = 1;
        top_3_index[2] = 1;

        for (int i=0;i< rep_nums.size(); i++) {
            current_num_count = occurrences.get(i);
            if (current_num_count < occurrences.get(top_3_index[0])) {
                top_3_index[2] = top_3_index[1];
                top_3_index[1] = top_3_index[0];
                top_3_index[0] = i;
            } else if (current_num_count < occurrences.get(top_3_index[1])) {
                top_3_index[2] = top_3_index[1];
                top_3_index[1] = i;
            } else if (current_num_count < occurrences.get(top_3_index[2])) {
                top_3_index[2] = i;
            }
        }

        for (int i2=0;i2<3; i2++) {
            top_3_num[i2] = rep_nums.get(top_3_index[i2]);
        }

        return top_3_num;
    }

    boolean check_in_list(ArrayList<Integer> rep_nums, Integer current_num) {
        boolean checker = false;
        for (int i = 0;i<rep_nums.size();i++) {
            if (rep_nums.get(i).equals(current_num)) {
                checker = true;
                break;
            }
        }
        return checker;
    }
}
