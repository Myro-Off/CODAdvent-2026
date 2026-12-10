import java.util.Scanner;

class Solution {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int count = scanner.nextInt();

        if (count == 0) {
            System.out.println(0);
            return;
        }

        int closest = scanner.nextInt();
        for (int i = 1; i < count; i++) {
            int temperature = scanner.nextInt();
            if (Math.abs(temperature) < Math.abs(closest)) {
                closest = temperature;
            } else if (Math.abs(temperature) == Math.abs(closest) && temperature > 0) {
                closest = temperature;
            }
        }

        System.out.println(closest);
    }
}
