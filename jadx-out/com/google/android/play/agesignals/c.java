package com.google.android.play.agesignals;

/* loaded from: /home/user/ff_apk/classes.dex */
public class c extends w3.C3360a {
    public c(int i9) {
        super(new com.google.android.gms.common.api.Status(i9, java.lang.String.format(java.util.Locale.getDefault(), "Age Signals Error: %d", java.lang.Integer.valueOf(i9))));
        if (i9 == 0) {
            throw new java.lang.IllegalArgumentException("errorCode should not be 0.");
        }
    }

    public int c() {
        return super.b();
    }
}
