public class App {
    public static void main(String[] args) throws Exception {
        // Opción 1
        System.out.printf("%5s%n", "*");
        System.out.printf("%6s%n", "* *");
        System.out.printf("%7s%n", "*   *");
        System.out.printf("%8s%n", "*     *");
        System.out.println("*********");

        System.out.println("");
        // Opción 2
        System.out.printf("%5s%n", "*");
        System.out.printf("%4s%2s%n", "*", "*");
        System.out.printf("%3s%4s%n", "*", "*");
        System.out.printf("%2s%6s%n", "*", "*");
        System.out.println("*********");
    }
}