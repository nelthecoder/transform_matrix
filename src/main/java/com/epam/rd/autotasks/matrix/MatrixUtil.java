package com.epam.rd.autotasks.matrix;

import java.util.Arrays;

public class MatrixUtil {

    /**
     * Transforms a square matrix in-place:
     * - Sets elements to 0 if they are left of the main diagonal,
     * - Sets elements to 1 if they are right of the main diagonal,
     * - Leaves diagonal elements unchanged.
     * Does nothing if the matrix is null, empty, or not square.
     *
     * @param matrix the input 2D array to transform
     */
    public static void transformMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0) {
            return;
        }
        int n = matrix.length;
        // Check for square matrix: all rows must be non-null and of length n
        for (int i = 0; i < n; i++) {
            if (matrix[i] == null || matrix[i].length != n) {
                return; // Not a square matrix, do nothing
            }
        }
        // Now safe to transform
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j < i) {
                    matrix[i][j] = 0;
                } else if (j > i) {
                    matrix[i][j] = 1;
                }
                // else (j == i): leave as is
            }
        }
    }

    public static void main(String[] args) {
        {
            int[][] matrix = null;
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = {};
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { {} };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { {}, {} };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { { 2, 3 }, { 4, 5, 6 } };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { { 2, 3 }, { 4, 5 }, {} };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { { 2, 3 }, { 4, 5 } };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { { 2, 4, 3, 3 }, { 5, 7, 8, 5 }, { 2, 4, 3, 3 }, { 5, 7, 8, 5 } };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {

            int[][] matrix = { { 2, 3 }, { 4, 5 }, { 6, 7 } };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }
        {
            int[][] matrix = { { 2, 4, 3, 3 }, { 5, 7, 8, 5 }, { 2, 4, 3, 3 } };
            transformMatrix(matrix);
            System.out.println(Arrays.deepToString(matrix));
        }

    }

}
