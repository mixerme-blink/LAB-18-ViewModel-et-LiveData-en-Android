package com.example.viewmodellivedatademoenrichi;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

public class MainActivity extends AppCompatActivity {

    private static final String KEY_CLASSIC_COUNT = "classic_count";

    private int classicCount = 0;

    private CounterViewModel viewModel;

    private TextView tvClassicCount;
    private TextView tvCount;
    private TextView tvLifecycleLog;

    private Button btnClassicIncrement;
    private Button btnIncrement;
    private Button btnDecrement;
    private Button btnReset;
    private Button btnBackgroundIncrement;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bindViews();

        if (savedInstanceState != null) {
            classicCount = savedInstanceState.getInt(KEY_CLASSIC_COUNT, 0);
        }
        renderClassicCount();

        viewModel = new ViewModelProvider(this).get(CounterViewModel.class);

        viewModel.getCount().observe(this, newCount -> {
            tvCount.setText(String.valueOf(newCount));
            tvLifecycleLog.setText(buildStatusText(newCount));
        });

        btnClassicIncrement.setOnClickListener(view -> {
            classicCount++;
            renderClassicCount();
        });

        btnIncrement.setOnClickListener(view -> viewModel.increment());
        btnDecrement.setOnClickListener(view -> viewModel.decrement());
        btnReset.setOnClickListener(view -> viewModel.reset());
        btnBackgroundIncrement.setOnClickListener(view -> viewModel.incrementFromBackground());
    }

    private void bindViews() {
        tvClassicCount = findViewById(R.id.tvClassicCount);
        tvCount = findViewById(R.id.tvCount);
        tvLifecycleLog = findViewById(R.id.tvLifecycleLog);

        btnClassicIncrement = findViewById(R.id.btnClassicIncrement);
        btnIncrement = findViewById(R.id.btnIncrement);
        btnDecrement = findViewById(R.id.btnDecrement);
        btnReset = findViewById(R.id.btnReset);
        btnBackgroundIncrement = findViewById(R.id.btnBackgroundIncrement);
    }

    private void renderClassicCount() {
        tvClassicCount.setText(String.valueOf(classicCount));
    }

    private String buildStatusText(Integer count) {
        return "LifecycleOwner : MainActivity\\n"
                + "Observer actif : STARTED / RESUMED\\n"
                + "Valeur observee : " + count + "\\n"
                + "Thread background : utilisez postValue()";
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_CLASSIC_COUNT, classicCount);
    }
}
