package com.google.firebase.messaging;

/* loaded from: /home/user/ff_apk/classes3.dex */
abstract class V {
    private static android.content.SharedPreferences b(android.content.Context context) {
        android.content.Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("com.google.firebase.messaging", 0);
    }

    static boolean c(android.content.Context context) {
        return b(context).getBoolean("proxy_notification_initialized", false);
    }

    static boolean d(android.content.SharedPreferences sharedPreferences, boolean z9) {
        return sharedPreferences.contains("proxy_retention") && sharedPreferences.getBoolean("proxy_retention", false) == z9;
    }

    static void e(android.content.Context context, boolean z9) {
        android.content.SharedPreferences.Editor edit = b(context).edit();
        edit.putBoolean("proxy_notification_initialized", z9);
        edit.apply();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(final android.content.Context context, com.google.firebase.messaging.GmsRpc gmsRpc, final boolean z9) {
        if (com.google.android.gms.common.util.o.i() && !d(b(context), z9)) {
            gmsRpc.k(z9).addOnSuccessListener(new androidx.privacysandbox.ads.adservices.measurement.l(), new com.google.android.gms.tasks.OnSuccessListener() { // from class: com.google.firebase.messaging.U
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(java.lang.Object obj) {
                    com.google.firebase.messaging.V.g(context, z9);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void g(android.content.Context context, boolean z9) {
        android.content.SharedPreferences.Editor edit = b(context).edit();
        edit.putBoolean("proxy_retention", z9);
        edit.apply();
    }
}
