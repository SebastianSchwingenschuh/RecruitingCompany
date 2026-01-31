public interface JobSubject {
    void registerObserver(JobObserver jobObserver);

    void unregisterObserver(JobObserver jobObserver);
}
