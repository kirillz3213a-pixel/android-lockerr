package com.example.locker;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LockActivity extends Activity {
    private static final String PREFS = "locker";
    private static final String KEY_PASS = "pass";
    private static final String DEFAULT_PASS = "1234";

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_lock);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED
                | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
                | WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD);

        final SharedPreferences sp = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        if (!sp.contains(KEY_PASS)) {
            sp.edit().putString(KEY_PASS, DEFAULT_PASS).apply();
        }

        final EditText input = findViewById(R.id.passInput);
        Button unlock = findViewById(R.id.unlockBtn);

        unlock.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String saved = sp.getString(KEY_PASS, DEFAULT_PASS);
                if (input.getText().toString().equals(saved)) {
                    finish();
                } else {
                    Toast.makeText(LockActivity.this, "Неверный пароль", Toast.LENGTH_SHORT).show();
                    input.setText("");
                }
            }
        });
    }

    @Override
    public void onBackPressed() {
        // кнопка "назад" заблокирована
    }
}
