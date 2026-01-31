import java.util.Collection;
import java.util.HashSet;

public class Applicant implements JobObserver {
    private String name;
    private double desiredPay;
    private HashSet<Skill> skills;

    private double highestPossiblePay;
    private int relevantJobOfferCount;

    public Applicant(String name, double desiredPay) {
        this.name = name;
        this.desiredPay = desiredPay;
        skills = new HashSet<>();
        relevantJobOfferCount = 0;
        highestPossiblePay = 0;
    }

    public String getName() {
        return name;
    }

    public double getDesiredPay() {
        return desiredPay;
    }

    public double getHighestPossiblePay() {
        return highestPossiblePay;
    }

    public int getRelevantJobOfferCount() {
        return relevantJobOfferCount;
    }

    public boolean addSkill(Skill skill) {
        if (this.skills.contains(skill)) {
            return false;
        }
        skills.add(skill);
        return true;
    }

    public boolean hasSkills(Collection<Skill> skills) {
        for (Skill skill : skills) {
            if (!this.skills.contains(skill)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean offerJob(JobOffer jobOffer) {
        if (jobOffer.getMaxPay() < this.desiredPay
                || !this.hasSkills(jobOffer.getRequiredSkills())) {
            return false;
        }
        if (this.highestPossiblePay < jobOffer.getMaxPay()) {
            this.highestPossiblePay = jobOffer.getMaxPay();
        }
        this.relevantJobOfferCount++;
        return true;
    }
}
