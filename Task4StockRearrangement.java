public class Task4StockRearrangement {
    public static void moveZerosToEnd(int[] quantities) {
        int insertPosition = 0;

        for (int i = 0; i < quantities.length; i++) {
            if (quantities[i] != 0) {
                quantities[insertPosition] = quantities[i];
                insertPosition++;
            }
        }

        while (insertPosition < quantities.length) {
            quantities[insertPosition] = 0;
            insertPosition++;
        }
    }

    public static void main(String[] args) {
        int[] quantities = { 0, 25, 0, 40, 15, 0, 30 };

        moveZerosToEnd(quantities);

        System.out.print("Rearranged stock: [");
        for (int i = 0; i < quantities.length; i++) {
            System.out.print(quantities[i]);
            if (i < quantities.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
