class Solution {
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        int layer = n / 2;
        for (int i = 0; i < layer; i++) {
            int border = n - i - 1;
            for (int j = i; j < border; j++) {
                int offset = j - i;
                int temp = matrix[i][j];
                matrix[i][j] = matrix[border - offset][i];
                matrix[border - offset][i] = matrix[border][border - offset];
                matrix[border][border - offset] = matrix[j][border];
                matrix[j][border] = temp;
            }
        }
    }
}
