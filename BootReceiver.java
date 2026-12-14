package com.example.locker;

import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context ctx, Intent i) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) {
            DevicePolicyManager dpm = (DevicePolicyManager)
                    ctx.getSystemService(Context.DEVICE_POLICY_SERVICE);
            ComponentName admin = new ComponentName(ctx, MainActivity.AdminReceiver.class);
            if (dpm.isAdminActive(admin)) {
                dpm.lockNow();
            }
            Intent lock = new Intent(ctx, LockActivity.class);
            lock.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            ctx.startActivity(lock);
        }
    }
}
