package com.google.android.play.core.integrity;

/* renamed from: com.google.android.play.core.integrity.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public class C1805a extends w3.C3360a {

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Throwable f21261b;

    C1805a(int i9, java.lang.Throwable th) {
        super(new com.google.android.gms.common.api.Status(i9, java.lang.String.format(java.util.Locale.ROOT, "Integrity API error (%d): %s.", java.lang.Integer.valueOf(i9), S4.a.a(i9))));
        if (i9 == 0) {
            throw new java.lang.IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f21261b = th;
    }

    @Override // java.lang.Throwable
    public final synchronized java.lang.Throwable getCause() {
        return this.f21261b;
    }
}
