package com.dts.freefireth;

/* loaded from: /home/user/ff_apk/classes.dex */
public class FFBroadcastReceiver extends android.content.BroadcastReceiver {
    public static final java.lang.String ACTION_LOCAL_NOTIFICATION = "com.dts.freefireth.action.LOCAL_NOTIFICATION";
    public static final java.lang.String LOG_TAG = "FFBrdcstRecver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(android.content.Context context, android.content.Intent intent) {
        android.os.Bundle bundleExtra;
        com.dts.freefireth._NtfTask _ntftask;
        if (context == null) {
            android.util.Log.w(com.dts.freefireth.FFAPI.LOG_TAG, "FFBroadcastReceiver.onReceive: context is null!!!");
            return;
        }
        try {
            if ("android.intent.action.BOOT_COMPLETED".equals(intent.getAction())) {
                com.dts.freefireth.FFLocalNotification._rescheduleAllLocalNtfs(context);
            }
            if (ACTION_LOCAL_NOTIFICATION.equals(intent.getAction()) && (bundleExtra = intent.getBundleExtra(com.dts.freefireth.FFLocalNotification.INTENT_EXTRA_LOCAL_NOTIFICATION_NAME)) != null && (_ntftask = (com.dts.freefireth._NtfTask) bundleExtra.getParcelable(com.dts.freefireth.FFLocalNotification.INTENT_EXTRA_LOCAL_NOTIFICATION_NAME)) != null) {
                com.dts.freefireth.FFLocalNotification._showLocalNtf(context, _ntftask, intent.getIntExtra(com.dts.freefireth.FFLocalNotification.INTENT_EXTRA_LOCAL_NOTIFICATION_INDEX_NAME, 0));
            }
        } catch (java.lang.Throwable th) {
            android.util.Log.e(LOG_TAG, "FFBroadcastReceiver.onReceive", th);
        }
    }
}
