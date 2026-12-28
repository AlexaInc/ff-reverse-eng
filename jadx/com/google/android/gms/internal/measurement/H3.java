package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class H3 extends Exception {
    public H3(String str) {
        super(str);
    }

    public H3(String str, Throwable th) {
        super("ContentProvider query failed", th);
    }
}
