public class exception1 {
    public static void main(String[] args) {
        int totalAmount = 50000;
        int quantity = 0;
        System.out.println("Order process Started");

        try {
            int pricePerItem = totalAmount / quantity;
            System.out.println("price for item:" + pricePerItem);
        } catch (ArithmeticException e) {
            System.out.println("Error: Quantity cannot be zero.");
        }

        System.out.println("Order details checked");

        try {
            int[] orderIds = {101, 102, 103};
            System.out.println("orderId:" + orderIds[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error : unable to process the order");
        }

        System.out.println("Application completed");
    }
} 
