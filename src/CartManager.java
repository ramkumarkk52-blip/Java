public class CartManager {
    private static Cart cart = new Cart();

    private CartManager() {}

    public static Cart getCart() {
        return cart;
    }
}
