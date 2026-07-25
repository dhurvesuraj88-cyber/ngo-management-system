import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "payment_details")
public class PaymentDetails extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "donation_id")
    private Donation donation;

}