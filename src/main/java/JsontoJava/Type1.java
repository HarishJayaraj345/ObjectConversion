package JsontoJava;

import java.io.File;
import com.fasterxml.jackson.databind.ObjectMapper;


public class Type1 {

    public static void main(String[] args) {

        try {
            File file = new File("D:\\dummydata\\Test1.json");

            ObjectMapper mapper = new ObjectMapper();

            // Store the result
            Cart cart = mapper.readValue(file, Cart.class);

            // Print to verify
//            System.out.println(cart.getCartId());
//            System.out.println(cart.getUser().getName());
            
            System.out.println(cart.getCartId());
            System.out.println(cart.getUser().getName());
            System.out.println(cart.getItems().size());
            System.out.println(cart.getPayment().getStatus());
            System.out.println(cart.getDelivery().getEstimatedDays());
            

        } catch (Exception ex) {
            ex.printStackTrace();   
        }
    }
}
