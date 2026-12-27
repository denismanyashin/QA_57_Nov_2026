import java.util.ArrayList;

public class    Main {
    private static final int EXPECTED_SIZE = 4;

    public static int sum(String[][] matrix) throws MyArraySizeException, MyArrayDataException {
        if (matrix == null || matrix.length != EXPECTED_SIZE) {
            throw new MyArraySizeException("Incorrect number of rows! Expected:" + EXPECTED_SIZE + ", got:" + matrix.length);
        }
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row] == null || matrix[row].length != EXPECTED_SIZE) {
                throw new MyArraySizeException("Row " + row + " has incorrect number of elements! Expected: " + EXPECTED_SIZE + ", got:" + matrix[row].length);
            }
        }

        int sum = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int column = 0; column < matrix[row].length; column++) {
                try {
                    sum += Integer.parseInt(matrix[row][column]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Invalid input at row=" + row + ", column=" + column + "! Got: " + matrix[row][column], e);
                }
            }
        }

        return sum;
    }

    public static void main(String[] args) {
        ArrayList<String[][]> matrices = new ArrayList<>();

        String[][] validMatrix = new String[][] {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        matrices.add(validMatrix);

        String[][] invalidNumberofRowsMatrix = new String[][] {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"}
        };
        matrices.add(invalidNumberofRowsMatrix);

        String[][] invalidNumberofElementsMatrix = new String[][] {
                {"1", "2", "3", "4"},
                {"5", "6"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };
        matrices.add(invalidNumberofElementsMatrix);

        String[][] invalidInputMatrix = new String[][] {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "Eleven", "12"},
                {"13", "14", "15", "16"}
        };
        matrices.add(invalidInputMatrix);

        for (String[][] matrix : matrices) {
            try {
                System.out.println("Sum of all elements of matrix = " + sum(matrix));
            } catch (MyArraySizeException | MyArrayDataException e ) {
                System.out.println(e);
            }
        }

        try {
            String[][] matrix = new String[3][3];
            matrix[-1][0] = "hello!";
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught " + e);
        }
    }
}