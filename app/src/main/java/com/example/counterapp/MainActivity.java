package com.example.counterapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

/*
 * Main entry point of the application.
 * Binds UI components to the ViewModel and sets up LiveData observers.
 * No business logic lives here — all state management is delegated.
 */
public class MainActivity extends AppCompatActivity {

    private CounterViewModel counterVM;

    private TextView displayCount, displayLog, displayStatus;
    private Button   plusBtn, minusBtn, resetBtn;
    private Button   stepOneBtn, stepFiveBtn, stepTenBtn, bgThreadBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindViews();
        initViewModel();
        attachObservers();
        registerButtonListeners();
    }

    private void bindViews() {
        displayCount  = findViewById(R.id.tvCount);
        displayLog    = findViewById(R.id.tvHistory);
        displayStatus = findViewById(R.id.tvStatus);
        plusBtn       = findViewById(R.id.btnIncrement);
        minusBtn      = findViewById(R.id.btnDecrement);
        resetBtn      = findViewById(R.id.btnReset);
        stepOneBtn    = findViewById(R.id.btnStep1);
        stepFiveBtn   = findViewById(R.id.btnStep5);
        stepTenBtn    = findViewById(R.id.btnStep10);
        bgThreadBtn   = findViewById(R.id.btnBackground);
    }

    private void initViewModel() {
        counterVM = new ViewModelProvider(this).get(CounterViewModel.class);
    }

    private void attachObservers() {
        counterVM.getCount() .observe(this, n  -> displayCount.setText(String.valueOf(n)));
        counterVM.getLog()   .observe(this, displayLog::setText);
        counterVM.getStatus().observe(this, displayStatus::setText);
    }

    private void registerButtonListeners() {
        plusBtn     .setOnClickListener(v -> counterVM.increment());
        minusBtn    .setOnClickListener(v -> counterVM.decrement());
        resetBtn    .setOnClickListener(v -> counterVM.reset());
        stepOneBtn  .setOnClickListener(v -> counterVM.setStep(1));
        stepFiveBtn .setOnClickListener(v -> counterVM.setStep(5));
        stepTenBtn  .setOnClickListener(v -> counterVM.setStep(10));
        bgThreadBtn .setOnClickListener(v -> counterVM.incrementOnBackground());
    }
}
