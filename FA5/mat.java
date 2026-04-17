package FA5;

import java.util.*;

class Matrix {
    int size;
    int[][] elements;
    public Matrix(int size) {
        this.size = size;
        elements = new int[size][size];
    }

    public void readMatrix(Scanner sc) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                elements[i][j] = sc.nextInt();
            }
        }
    }

    public Matrix add(Matrix other) {
        Matrix result = new Matrix(size);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                result.elements[i][j] = this.elements[i][j] + other.elements[i][j];
            }
        }

        return result;
    }

  
    public Matrix multiply(Matrix other) {
        Matrix result = new Matrix(size);

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                for (int k = 0; k < size; k++) {
                    result.elements[i][j] += this.elements[i][k] * other.elements[k][j];
                }
            }
        }

        return result;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(elements[i][j] + " ");
            }
        }
        System.out.println();
    }
}

public class mat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Matrix A = new Matrix(n);
        Matrix B = new Matrix(n);

        A.readMatrix(sc);
        B.readMatrix(sc);

        Matrix sum = A.add(B);
        Matrix product = A.multiply(B);

        sum.display();
        product.display();

        sc.close();
    }
}
