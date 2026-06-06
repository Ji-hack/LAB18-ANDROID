package com.example.counterapp;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/*
 * CounterViewModel holds and manages the counter state across configuration changes.
 * Exposes three observable streams: current count, last operation log, and range status.
 */
public class CounterViewModel extends ViewModel {

    private static final int INITIAL_VALUE = 0;
    private static final int HIGH_THRESHOLD = 10;
    private static final int LOW_THRESHOLD  = -10;

    private final MutableLiveData<Integer> countLiveData  = new MutableLiveData<>(INITIAL_VALUE);
    private final MutableLiveData<String>  logLiveData    = new MutableLiveData<>("Ready");
    private final MutableLiveData<String>  statusLiveData = new MutableLiveData<>("Neutral");

    private int step = 1;

    /** Increases counter by the current step. */
    public void increment() {
        int updated = safeGet(countLiveData) + step;
        countLiveData.setValue(updated);
        logLiveData.setValue("+" + step + " → " + updated);
        updateStatus(updated);
    }

    /** Decreases counter by the current step. */
    public void decrement() {
        int updated = safeGet(countLiveData) - step;
        countLiveData.setValue(updated);
        logLiveData.setValue("-" + step + " → " + updated);
        updateStatus(updated);
    }

    /** Resets counter and clears history. */
    public void reset() {
        countLiveData.setValue(INITIAL_VALUE);
        logLiveData.setValue("Reset to zero");
        statusLiveData.setValue("Neutral");
    }

    /** Updates the increment/decrement step value. */
    public void setStep(int newStep) {
        step = newStep;
    }

    /** Increments the counter from a background thread using postValue. */
    public void incrementOnBackground() {
        new Thread(() -> {
            int current = safeGet(countLiveData);
            countLiveData.postValue(current + step);
        }).start();
    }

    private void updateStatus(int value) {
        String label;
        if (value > HIGH_THRESHOLD)       label = "Very High";
        else if (value > 0)               label = "Positive";
        else if (value == 0)              label = "Neutral";
        else if (value >= LOW_THRESHOLD)  label = "Negative";
        else                              label = "Very Low";
        statusLiveData.setValue(label);
    }

    private int safeGet(MutableLiveData<Integer> data) {
        Integer val = data.getValue();
        return val != null ? val : 0;
    }

    public LiveData<Integer> getCount()  { return countLiveData; }
    public LiveData<String>  getLog()    { return logLiveData; }
    public LiveData<String>  getStatus() { return statusLiveData; }
}
