package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
abstract class E0 {
    static void a(java.lang.Throwable th) {
        if ((th instanceof java.lang.Error) && !(th instanceof java.lang.StackOverflowError)) {
            throw ((java.lang.Error) th);
        }
    }
}
