// public class hollow {
//     public class HollowGunPattern {

//     public static void hollowGun(int n) {

//         // Top horizontal bar
//         for (int i = 1; i <= n; i++) {
//             System.out.print("*");
//         }
//         System.out.println();

//         // Vertical handle (left side)
//         for (int i = 1; i <= n - 3; i++) {
//             System.out.print("*");  // left border
//             for (int j = 1; j <= n - 2; j++) {
//                 System.out.print(" ");
//             }
//             System.out.println();
//         }

//         // Middle horizontal bar (gun body)
//         System.out.print("*");
//         for (int i = 1; i <= n - 3; i++) System.out.print(" ");
//         for (int i = 1; i <= n; i++) System.out.print("*");
//         System.out.println();

//         // Lower body (hollow rectangle)
//         for (int i = 1; i <= n - 3; i++) {
//             System.out.print("*");
//             for (int j = 1; j <= n - 3; j++) System.out.print(" ");
//             System.out.print("*");
//             for (int j = 1; j <= n - 3; j++) System.out.print(" ");
//             System.out.println("*");
//         }

//         // Bottom closing line
//         for (int i = 1; i <= n - 2;
//     }
public class HollowGunPattern {

    public static void main(String[] args) {
        int size = 12; // change this (>=8 recommended) to scale the pattern
        drawHollowGun(size);
    }

    public static void drawHollowGun(int size) {
        if (size < 8) size = 8;

        // dimensions derived from size for a reasonable-looking gun
        int barrelHeight = Math.max(1, size / 6);
        int barrelLength = size * 2;
        int bodyHeight = Math.max(2, size / 3);
        int bodyLength = size;
        int handleHeight = Math.max(2, size / 3);
        int handleWidth = Math.max(2, size / 4);

        // canvas size
        int rows = barrelHeight + bodyHeight + handleHeight + 3;
        int cols = barrelLength + bodyLength + 6;
        char[][] canvas = new char[rows][cols];

        // fill with spaces
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) canvas[r][c] = ' ';
        }

        // positions
        int barrelTop = 0;
        int barrelLeft = 0;
        int barrelBottom = barrelTop + barrelHeight - 1;
        int barrelRight = barrelLeft + barrelLength - 1;

        int bodyTop = barrelBottom + 1;
        int bodyLeft = barrelLeft + Math.max(0, (barrelLength - bodyLength) / 2);
        int bodyBottom = bodyTop + bodyHeight - 1;
        int bodyRight = bodyLeft + bodyLength - 1;

        int handleTop = bodyBottom + 1;
        int handleLeft = bodyRight - handleWidth + 1;
        int handleBottom = handleTop + handleHeight - 1;
        int handleRight = bodyRight + 1; // small overlap to look attached

        // helper to draw hollow rectangle on canvas, boundaries included
        drawHollowRect(canvas, barrelTop, barrelLeft, barrelBottom, barrelRight);
        drawHollowRect(canvas, bodyTop, bodyLeft, bodyBottom, bodyRight);
        drawHollowRect(canvas, handleTop, handleLeft, handleBottom, handleRight);

        // small decorative muzzle star at very front of barrel (single star)
        if (barrelRight + 1 < cols) canvas[barrelTop + barrelHeight / 2][barrelRight + 1] = '*';

        // print canvas
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) System.out.print(canvas[r][c]);
            System.out.println();
        }
    }

    // draws a hollow rectangle (stars at perimeter)
    private static void drawHollowRect(char[][] canvas, int top, int left, int bottom, int right) {
        int rows = canvas.length;
        int cols = canvas[0].length;
        // clamp to canvas bounds
        top = Math.max(0, top);
        left = Math.max(0, left);
        bottom = Math.min(rows - 1, bottom);
        right = Math.min(cols - 1, right);
        // top & bottom edges
        for (int c = left; c <= right; c++) {
            canvas[top][c] = '*';
            canvas[bottom][c] = '*';
        }
        // left & right edges
        for (int r = top; r <= bottom; r++) {
            canvas[r][left] = '*';
            canvas[r][right] = '*';
        }
    }
}

