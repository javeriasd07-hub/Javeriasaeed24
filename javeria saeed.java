import java.util.Scanner;

 class assignment {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] matrix = new int[3][3];

        System.out.println("Enter elements of 3x3 matrix:");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        int sum = 0;
        for (int j = 0; j < 3; j++) {
            sum += matrix[0][j];
        }

        boolean isMagic = true;

        for (int i = 1; i < 3; i++) {
            int rowSum = 0;
            for (int j = 0; j < 3; j++) {
                rowSum += matrix[i][j];
            }
            if (rowSum != sum) {
                isMagic = false;
                break;
            }
        }

        for (int j = 0; j < 3 && isMagic; j++) {
            int colSum = 0;
            for (int i = 0; i < 3; i++) {
                colSum += matrix[i][j];
            }
            if (colSum != sum) {
                isMagic = false;
                break;
            }
        }

        int diag1 = 0, diag2 = 0;
        for (int i = 0; i < 3; i++) {
            diag1 += matrix[i][i];
            diag2 += matrix[i][2 - i];
        }

        if (diag1 != sum || diag2 != sum) {
            isMagic = false;
        }

        if (isMagic) {
            System.out.println("It is a Magic Square.");
        } else {
            System.out.println("It is NOT a Magic Square.");
        }


    }
}
        