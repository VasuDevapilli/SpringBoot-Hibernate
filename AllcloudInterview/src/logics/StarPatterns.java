package logics;

public class StarPatterns {

    // 1. Square Star Pattern
    public static void squareStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 2. Inverted Pyramid Star Pattern
    public static void invertedPyramidStarPattern(int n) {
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < n - i; j++) System.out.print(" ");
            for (int j = 0; j < i * 2 - 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // 3. Pyramid Star Pattern
    public static void pyramidStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = n - i - 1; j > 0; j--) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // 4. Diamond Star Pattern
    public static void diamondStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = n - i - 1; j > 0; j--) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - i - 1; j > 0; j--) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // 5. Hollow Square Star Pattern
    public static void hollowSquareStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || i == n - 1 || j == 0 || j == n - 1)
                    System.out.print("* ");
                else
                    System.out.print("  ");
            }
            System.out.println();
        }
    }

    // 6. Butterfly Pattern
    public static void butterflyPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    // 7. Downward Triangle Star Pattern
    public static void downwardTriangleStarPattern(int n) {
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) System.out.print("* ");
            System.out.println();
        }
    }

    // 8. Hollow Diamond Star Pattern
    public static void hollowDiamondStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) {
                if (j == 0 || j == i * 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
        for (int i = n - 2; i >= 0; i--) {
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) {
                if (j == 0 || j == i * 2)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // 9. Cross Star Pattern
    public static void crossStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || i + j == n - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // 10. Hollow Pyramid Star Pattern
    public static void hollowPyramidStarPattern(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n - i - 1; j++) System.out.print(" ");
            for (int j = 0; j < i * 2 + 1; j++) {
                if (j == 0 || j == i * 2 || i == n - 1)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5; // Size of the patterns

        System.out.println("1. Square Star Pattern");
        squareStarPattern(n);

        System.out.println("\n2. Inverted Pyramid Star Pattern");
        invertedPyramidStarPattern(n);

        System.out.println("\n3. Pyramid Star Pattern");
        pyramidStarPattern(n);

        System.out.println("\n4. Diamond Star Pattern");
        diamondStarPattern(n);

        System.out.println("\n5. Hollow Square Star Pattern");
        hollowSquareStarPattern(n);

        System.out.println("\n6. Butterfly Pattern");
        butterflyPattern(n);

        System.out.println("\n7. Downward Triangle Star Pattern");
        downwardTriangleStarPattern(n);

        System.out.println("\n8. Hollow Diamond Star Pattern");
        hollowDiamondStarPattern(n);

        System.out.println("\n9. Cross Star Pattern");
        crossStarPattern(n);

        System.out.println("\n10. Hollow Pyramid Star Pattern");
        hollowPyramidStarPattern(n);
    }
}

