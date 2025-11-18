import java.util.*;

public class TreeSetExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeSet<Integer> numbers = new TreeSet<>();
        System.out.println("Enter numbers (enter -1 to stop):");
        System.out.println("Enter -1 to Stop");
        while (true) {
            int num = sc.nextInt();
            if (num == -1) break; 
            numbers.add(num);     
        }
        System.out.println("Numbers in ascending order:");
        System.out.println(numbers);
    }
}