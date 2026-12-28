package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* renamed from: com.google.android.gms.internal.play_billing.p1, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class C1203p1 extends IOException {
    C1203p1(long j5, long j6, int i5, Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", Long.valueOf(j5), Long.valueOf(j6), Integer.valueOf(i5))), th);
    }

    C1203p1(Throwable th) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
    }
}
