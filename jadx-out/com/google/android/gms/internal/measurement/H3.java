package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class H3 extends java.lang.Exception {
    public H3(java.lang.String str) {
        super(str);
    }

    public H3(java.lang.String str, java.lang.Throwable th) {
        super("ContentProvider query failed", th);
    }
}
