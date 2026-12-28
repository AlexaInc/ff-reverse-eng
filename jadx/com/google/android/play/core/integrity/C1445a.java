package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.Status;
import java.util.Locale;
import w3.C2438a;

/* renamed from: com.google.android.play.core.integrity.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public class C1445a extends C2438a {

    /* renamed from: b, reason: collision with root package name */
    private final Throwable f18178b;

    C1445a(int i5, Throwable th) {
        super(new Status(i5, String.format(Locale.ROOT, "Integrity API error (%d): %s.", Integer.valueOf(i5), S4.a.a(i5))));
        if (i5 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f18178b = th;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f18178b;
    }
}
