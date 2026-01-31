import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class RecruitingCompany implements JobSubject {
    private static final int PREMIUM_OFFER_PLACEMENT = 1000;
    private static final int NORMAL_OFFER_PLACEMENT = 500;
    private static final int INTERESTED_APPLICANT_BONUS = 200;

    private List<JobObserver> observers;
    private PriorityQueue<JobOffer> jobOffers;
    private int revenue;

    public RecruitingCompany() {
        observers = new ArrayList<>();
        jobOffers = new PriorityQueue<>();
        revenue = 0;
    }

    public int getRevenue() {
        return revenue;
    }

    public void placeOffer(JobOffer jobOffer) {
        if (jobOffer.isPremium()) {
            revenue += PREMIUM_OFFER_PLACEMENT;
        } else {
            revenue += NORMAL_OFFER_PLACEMENT;
        }
        jobOffers.add(jobOffer);
    }

    public void placeOffersFromFile(String filePath) {
        //link;is_premium;description;company;experience;min_pay;max_pay;qualifications
        //https://www.karriere.at/jobs/5799902;;Data Scientist;7LYTIX GmbH;3;2556.0;;AI,DB

        try {
            List<String> lines = Files.readAllLines(Path.of(filePath));
            lines.removeFirst();
            for (String line : lines) {
                placeOffer(JobOfferFactory.createFromString(line));
            }
        } catch (IOException e) {
            throw new RuntimeException("Exception occured while reading file", e.getCause());
        }
    }

    public boolean sendOutOffer() {
        JobOffer firstOffer = jobOffers.poll();
        if (firstOffer == null) {
            return false;
        }
        for (JobObserver jobObserver : observers) {
            boolean interested = jobObserver.offerJob(firstOffer);
            if (interested) {
                revenue += INTERESTED_APPLICANT_BONUS;
            }
        }
        return true;
    }

    @Override
    public void registerObserver(JobObserver jobObserver) {
        if (!observers.contains(jobObserver)) {
            observers.add(jobObserver);
        }
    }

    @Override
    public void unregisterObserver(JobObserver jobObserver) {
        observers.remove(jobObserver);
    }


}
