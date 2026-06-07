package com.example.viewmodellivedatademoenrichi;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;

public class CounterViewModel extends ViewModel {

    private static final String KEY_COUNT = "count";

    private final SavedStateHandle savedStateHandle;
    private final MutableLiveData<Integer> countLiveData = new MutableLiveData<>();

    public CounterViewModel(SavedStateHandle savedStateHandle) {
        this.savedStateHandle = savedStateHandle;

        Integer restored = savedStateHandle.get(KEY_COUNT);
        if (restored == null) {
            restored = 0;
        }
        countLiveData.setValue(restored);
    }

    public LiveData<Integer> getCount() {
        return countLiveData;
    }

    public void increment() {
        updateCountBy(1);
    }

    public void decrement() {
        updateCountBy(-1);
    }

    public void reset() {
        setCount(0);
    }

    public void incrementFromBackground() {
        new Thread(() -> {
            Integer current = countLiveData.getValue();
            if (current == null) {
                current = 0;
            }

            int next = current + 1;
            savedStateHandle.set(KEY_COUNT, next);
            countLiveData.postValue(next);
        }).start();
    }

    private void updateCountBy(int step) {
        Integer current = countLiveData.getValue();
        if (current == null) {
            current = 0;
        }

        setCount(current + step);
    }

    private void setCount(int value) {
        savedStateHandle.set(KEY_COUNT, value);
        countLiveData.setValue(value);
    }
}
