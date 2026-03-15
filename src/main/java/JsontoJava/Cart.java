package JsontoJava;

import java.util.List;

public class Cart {

    private String cartId;
    private User user;
    private List<Product> items;
    private Payment payment;
    private Delivery delivery;

    public Cart() {}

    public Cart(String cartId, User user, List<Product> items, Payment payment, Delivery delivery) {
        this.cartId = cartId;
        this.user = user;
        this.items = items;
        this.payment = payment;
        this.delivery = delivery;
    }

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Product> getItems() {
        return items;
    }

    public void setItems(List<Product> items) {
        this.items = items;
    }

    public Payment getPayment() {
        return payment;
    }

    public void setPayment(Payment payment) {
        this.payment = payment;
    }

    public Delivery getDelivery() {
        return delivery;
    }

    public void setDelivery(Delivery delivery) {
        this.delivery = delivery;
    }
}
