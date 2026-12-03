public class Main {
    public static void main(String[] args) {
        int count = 0;

        for (int number = 1; number <= 50; number++) {
            if (number % 3 == 0) {
                count++;
            }
        }

        System.out.println("Count = " + count);
    }
}
