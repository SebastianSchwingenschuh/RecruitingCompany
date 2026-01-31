import java.util.Collection;
import java.util.HashSet;

public class Applicant implements JobObserver {
    private String name;
    private double desiredPay;
    private HashSet<Skill> skills;

    private int relevantJobOfferCount;

    public Applicant(String name, double desiredPay) {
        this.name = name;
        this.desiredPay = desiredPay;
        relevantJobOfferCount = 0;
    }

    public String getName() {
        return name;
    }

    public double getDesiredPay() {
        return desiredPay;
    }

    public double getHighestPossiblePay(){
        return -1;
    }

    public int getRelevantJobOfferCount() {
        return relevantJobOfferCount;
    }

    public boolean addSkill(Skill skill){
        return false;
    }

    public boolean hasSkills(Collection<Skill> skills){
        return false;
    }

    @Override
    public boolean offerJob(JobOffer jobOffer) {
        return false;
    }
}
