package ph.edu.nu.pareno.toy;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "LabCheckLifecycle";
    private static final String KEY_LOG = "key_lifecycle_log";

    private TextView tvLifecycleLog;

    private final StringBuilder traceBuilder = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvLifecycleLog = findViewById(R.id.tvLifecycleLog);
        Button btnSimulateTick = findViewById(R.id.btnSimulateTick);

        if (savedInstanceState != null) {
            traceBuilder.append(
                    savedInstanceState.getString(KEY_LOG, "")
            );
        }

        recordEvent("onCreate");

        btnSimulateTick.setOnClickListener(v ->
                recordEvent("Manual check-in probe\n(pkg="
                        + getPackageName() + ")")
        );
    }

    @Override
    protected void onStart() {
        super.onStart();
        recordEvent("onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        recordEvent("onResume");
    }

    @Override
    protected void onPause() {
        recordEvent("onPause");
        super.onPause();
    }

    @Override
    protected void onStop() {
        recordEvent("onStop");
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        recordEvent("onDestroy");
        super.onDestroy();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        outState.putString(KEY_LOG, traceBuilder.toString());
        super.onSaveInstanceState(outState);
    }

    private void recordEvent(String eventName) {

        String ts = new SimpleDateFormat(
                "HH:mm:ss",
                Locale.getDefault()
        ).format(new Date());

        String line = "[" + ts + "] " + eventName + "\n";

        traceBuilder.append(line);

        Log.d(TAG, line.trim());

        if (tvLifecycleLog != null) {
            tvLifecycleLog.setText(traceBuilder.toString());
        }
    }
}
