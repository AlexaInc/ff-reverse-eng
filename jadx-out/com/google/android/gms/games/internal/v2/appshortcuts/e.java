package com.google.android.gms.games.internal.v2.appshortcuts;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    /* synthetic */ e(X3.q qVar) {
    }

    public static com.google.android.gms.games.internal.v2.appshortcuts.e b(android.content.Context context) {
        return android.os.Build.VERSION.SDK_INT < 25 ? new com.google.android.gms.games.internal.v2.appshortcuts.a() : new com.google.android.gms.games.internal.v2.appshortcuts.d(context);
    }

    public void a() {
    }
}
