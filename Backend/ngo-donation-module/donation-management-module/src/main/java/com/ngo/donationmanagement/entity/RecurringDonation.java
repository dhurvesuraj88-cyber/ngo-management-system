import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "recurring_donation")
public class RecurringDonation extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "donation_id")
    private Donation donation;

}