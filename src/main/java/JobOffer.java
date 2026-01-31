import java.util.HashSet;

public class JobOffer implements Comparable<JobOffer>{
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
        this.minPay = minPay;
        this.isPremium = isPremium;
        this.requiredSkills = requiredSkills;
    }

    public JobOffer(int id, String description, String company, double minPay, double maxPay, HashSet<Skill> requiredSkills, boolean isPremium) {
        this(id, description, company, minPay, requiredSkills, isPremium);
        this.maxPay = maxPay;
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
        this.minPay = minPay;
    }

    public void setMaxPay(double maxPay) {
        this.maxPay = maxPay;
    }

    @Override
    public int compareTo(JobOffer o) {
        return 0;
    }
}
