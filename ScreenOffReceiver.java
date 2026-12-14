package com.example.locker;

import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public class ScreenOffReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent i) {
        DevicePolicyManager dpm = (DevicePolicyManager)
                ctx.getSystemService(Context.DEVICE_POLICY_SERVICE);
        ComponentName admin = new ComponentName(ctx, MainActivity.AdminReceiver.class);
        if (dpm.isAdminActive(admin)) {
            dpm.lockNow();
        }
    }
}
