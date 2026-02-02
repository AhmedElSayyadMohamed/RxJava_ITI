package com.example.rxjava_lab1;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;
import java.util.concurrent.TimeUnit;

import io.reactivex.rxjava3.core.Observable;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "RxJavaLabs";

    Button btnFromArray, btnFromIterable;
    Button btnIntervalRange, btnNever;
    TextView txtResult;

    private Integer[] arrays = {0, 1, 2, 3, 4, 5};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnFromArray = findViewById(R.id.btnFromArray);
        btnFromIterable = findViewById(R.id.btnFromIterable);
        btnIntervalRange = findViewById(R.id.btnIntervalRange);
        btnNever = findViewById(R.id.btnNever);
        txtResult = findViewById(R.id.txtResult);

        btnFromArray.setOnClickListener(v -> fromArrayObservable());
        btnFromIterable.setOnClickListener(v -> fromIterableObservable());
        btnIntervalRange.setOnClickListener(v -> intervalRangeObservable());
        btnNever.setOnClickListener(v -> neverObservable());
    }

    private void fromArrayObservable() {
        txtResult.setText("");

        Observable.fromArray(arrays)
                .subscribe(
                        item -> txtResult.append("FromArray - onNext: " + item + "\n"),
                        error -> Log.e(TAG, "FromArray Error", error),
                        () -> txtResult.append("FromArray - onComplete\n")
                );
    }

    private void fromIterableObservable() {
        txtResult.setText("");

        Observable.fromIterable(Arrays.asList(arrays))
                .subscribe(
                        item -> txtResult.append("FromIterable - onNext: " + item + "\n"),
                        error -> Log.e(TAG, "FromIterable Error", error),
                        () -> txtResult.append("FromIterable - onComplete\n")
                );
    }

    private void intervalRangeObservable() {
        txtResult.setText("");

        Observable.intervalRange(
                1,
                5,
                0,
                1,
                TimeUnit.SECONDS
        ).subscribe(
                item -> txtResult.append("IntervalRange - onNext: " + item + "\n"),
                error -> Log.e(TAG, "Interval Error", error),
                () -> txtResult.append("IntervalRange - onComplete\n")
        );
    }

    private void neverObservable() {
        txtResult.setText("");
        txtResult.append("Never started...\n");

        Observable.never()
                .subscribe(
                        item -> txtResult.append("Never - onNext: " + item + "\n"),
                        error -> Log.e(TAG, "Never Error", error),
                        () -> txtResult.append("Never - onComplete\n")
                );
    }
}
