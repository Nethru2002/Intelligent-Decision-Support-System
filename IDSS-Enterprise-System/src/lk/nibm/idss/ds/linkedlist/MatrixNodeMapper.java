package lk.nibm.idss.ds.linkedlist;

public class MatrixNodeMapper {
    public static class MatrixNode {
        public int data;
        public MatrixNode right;
        public MatrixNode down;
        public MatrixNode(int data) {
            this.data = data;
        }
    }

    public static MatrixNode buildMesh(int[][] mat) {
        int rows = mat.length;
        int cols = mat[0].length;
        MatrixNode[][] nodes = new MatrixNode[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                nodes[i][j] = new MatrixNode(mat[i][j]);
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (j + 1 < cols) nodes[i][j].right = nodes[i][j + 1];
                if (i + 1 < rows) nodes[i][j].down = nodes[i + 1][j];
            }
        }
        return nodes[0][0];
    }
}