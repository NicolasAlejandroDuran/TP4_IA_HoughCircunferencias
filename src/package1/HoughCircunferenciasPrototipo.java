package package1;

public class HoughCircunferenciasPrototipo {

    private static final int WIDTH = 30;
    private static final int HEIGHT = 30;

    public static void main(String[] args) {

        int expectedRadius = 7;

        boolean[][] image = createCircleImage(15, 14, expectedRadius);

        System.out.println("Imagen binaria de prueba con aro simplificado:");
        printImage(image);

        int[][] accumulator = new int[HEIGHT][WIDTH];

        for (int y = 0; y < HEIGHT; y++) {
            for (int x = 0; x < WIDTH; x++) {

                if (image[y][x]) {
                    for (int theta = 0; theta < 360; theta++) {
                        double radians = Math.toRadians(theta);

                        int a = (int) Math.round(x - expectedRadius * Math.cos(radians));
                        int b = (int) Math.round(y - expectedRadius * Math.sin(radians));

                        if (a >= 0 && a < WIDTH && b >= 0 && b < HEIGHT) {
                            accumulator[b][a]++;
                        }
                    }
                }
            }
        }

        int bestA = 0;
        int bestB = 0;
        int maxVotes = 0;

        for (int b = 0; b < HEIGHT; b++) {
            for (int a = 0; a < WIDTH; a++) {
                if (accumulator[b][a] > maxVotes) {
                    maxVotes = accumulator[b][a];
                    bestA = a;
                    bestB = b;
                }
            }
        }

        System.out.println("\nCentro detectado del aro:");
        System.out.println("A = " + bestA + ", B = " + bestB + ", Radio = " + expectedRadius);
        System.out.println("Votos acumulados: " + maxVotes);

        System.out.println("\nInterpretación:");
        System.out.println("El punto detectado representa el centro aproximado del aro C.");
        System.out.println("En el caso del motor, este punto equivaldría a la posición A.");
    }

    private static boolean[][] createCircleImage(int centerX, int centerY, int radius) {
        boolean[][] image = new boolean[HEIGHT][WIDTH];

        for (int theta = 0; theta < 360; theta += 4) {
            double radians = Math.toRadians(theta);

            int x = (int) Math.round(centerX + radius * Math.cos(radians));
            int y = (int) Math.round(centerY + radius * Math.sin(radians));

            if (x >= 0 && x < WIDTH && y >= 0 && y < HEIGHT) {
                image[y][x] = true;
            }
        }

        // Ruido simulado
        image[3][3] = true;
        image[25][22] = true;
        image[8][24] = true;
        image[20][5] = true;

        return image;
    }

    private static void printImage(boolean[][] image) {
        for (int y = 0; y < image.length; y++) {
            for (int x = 0; x < image[0].length; x++) {
                System.out.print(image[y][x] ? "#" : ".");
            }
            System.out.println();
        }
    }
}