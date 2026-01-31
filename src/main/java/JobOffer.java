import java.util.HashSet;
import java.util.Objects;

public class JobOffer implements Comparable<JobOffer> {
    private static final double AUT_COLLECTIVE_MIN_PAY = 1614;
    private static final double MAX_PAY_FACTOR = 1.5;

    private int id;
    private String description;
    private String company;
    private double minPay;
    private double maxPay;
    private HashSet<Skill> requiredSkills;
    private boolean isPremium;

    public JobOffer(int id, String description, String company, double minPay, HashSet<Skill> requiredSkills, boolean isPremium) {
        this.id = id;
        this.description = description;
        this.company = company;
        this.setMinPay(minPay);
        this.setMaxPay(MAX_PAY_FACTOR * this.getMinPay());
        this.isPremium = isPremium;
        this.requiredSkills = requiredSkills;
    }

    public JobOffer(int id, String description, String company, double minPay, double maxPay, HashSet<Skill> requiredSkills, boolean isPremium) {
        this(id, description, company, minPay, requiredSkills, isPremium);
        this.setMaxPay(maxPay);
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getCompany() {
        return company;
    }

    public double getMinPay() {
        return minPay;
    }

    public double getMaxPay() {
        return maxPay;
    }

    public HashSet<Skill> getRequiredSkills() {
        return (HashSet<Skill>) requiredSkills.clone();
    }

    public boolean isPremium() {
        return isPremium;
    }

    public void setMinPay(double minPay) {
        if(minPay < AUT_COLLECTIVE_MIN_PAY || (minPay > this.getMaxPay() && this.getMaxPay() > 0)){
            throw new IllegalArgumentException(String.format("Invalid pay specified!", minPay, this.getMaxPay()));
        }
        this.minPay = minPay;
    }

    public void setMaxPay(double maxPay) {
        if(maxPay == 0){
            maxPay = this.getMinPay() * MAX_PAY_FACTOR;
        }
        else if(maxPay < this.getMinPay()){
            throw new IllegalArgumentException(String.format("Invalid pay specified!", this.getMinPay(), maxPay));
        }
            this.maxPay = maxPay;
    }

    @Override
    public int compareTo(JobOffer o) {
        int compareIsPrem = -Boolean.compare(this.isPremium(), o.isPremium());
        if(compareIsPrem == 0){
            return -Double.compare(this.getMaxPay(), o.getMaxPay());
        }
        return compareIsPrem;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        JobOffer jobOffer = (JobOffer) o;
        return id == jobOffer.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
