package com.google.android.gms.games.internal.v2.resolution;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class a {
    a() {
    }

    public static com.google.android.gms.games.internal.v2.resolution.a a() {
        return new com.google.android.gms.games.internal.v2.resolution.a();
    }

    public static final com.google.android.gms.tasks.Task b(android.app.Activity activity, android.app.PendingIntent pendingIntent) {
        com.google.android.gms.games.internal.v2.resolution.zza zzaVar = new com.google.android.gms.games.internal.v2.resolution.zza();
        android.content.Intent intent = new android.content.Intent(activity, (java.lang.Class<?>) com.google.android.gms.games.internal.v2.resolution.GamesResolutionActivity.class);
        intent.putExtra("pendingIntent", pendingIntent);
        intent.putExtra("resultReceiver", zzaVar);
        activity.startActivity(intent);
        return zzaVar.i();
    }
}
