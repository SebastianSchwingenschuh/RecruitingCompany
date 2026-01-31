import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

public class RecruitingCompany implements JobSubject{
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

    public void placeOffer(JobOffer jobOffer){

    }

    public void placeOffersFromFile(String filePath) {
    }

    public boolean sendOutOffer(){
        return false;
    }

    @Override
    public void registerObserver(JobObserver jobObserver) {

    }

    @Override
    public void unregisterObserver(JobObserver jobObserver) {

    }


}
