package com.wabugx.full;

import android.app.*;
import android.content.Intent;
import android.os.*;

public class InvisibleService extends Service {
    private static final String CH = "wabugx";

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(1, buildNotif());
        return START_STICKY;
    }

    private Notification buildNotif() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager nm = getSystemService(NotificationManager.class);
            nm.createNotificationChannel(new NotificationChannel(
                CH, "WABugX", NotificationManager.IMPORTANCE_LOW));
        }
        return new Notification.Builder(this, CH)
            .setContentTitle("WABugX").setContentText("INVISIBLE active")
            .setSmallIcon(android.R.drawable.ic_dialog_alert).build();
    }

    @Override public IBinder onBind(Intent i) { return null; }
}
