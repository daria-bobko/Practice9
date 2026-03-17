import lombok.Builder;

@Builder
public class CheckoutRequest {
    private long orderId;
    private String userEmail;
    private double total;
}