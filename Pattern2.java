public class Pattern2 {
    public static void main(String[] args) {
        int n = 5; // size of the pattern

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                // print star at border or diagonal
                if (i == 0 || j == 0 || i == n - 1 || j == n - 1 || i == j) {
                    System.out.print("* ");
                } else {
                    System.out.print("  "); // space
                }
            }
            System.out.println();
            }
    }        
}