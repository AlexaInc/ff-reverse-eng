package com.twitter.sdk.android.core;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class f {
    public static boolean a(android.content.Context context, android.content.Intent intent) {
        return !context.getPackageManager().queryIntentActivities(intent, 0).isEmpty();
    }
}
