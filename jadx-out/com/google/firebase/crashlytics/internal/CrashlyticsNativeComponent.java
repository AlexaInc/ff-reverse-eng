package com.google.firebase.crashlytics.internal;

/* loaded from: /home/user/ff_apk/classes3.dex */
public interface CrashlyticsNativeComponent {
    s5.g getSessionFileProvider(java.lang.String str);

    boolean hasCrashDataForCurrentSession();

    boolean hasCrashDataForSession(java.lang.String str);

    void prepareNativeSession(java.lang.String str, java.lang.String str2, long j9, x5.G g9);
}
