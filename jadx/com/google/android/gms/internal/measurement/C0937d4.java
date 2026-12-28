package com.google.android.gms.internal.measurement;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.measurement.d4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0937d4 extends AbstractC1000k4 {
    C0937d4(C0973h4 c0973h4, String str, Long l5, boolean z5) {
        super(c0973h4, str, l5, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k4
    final /* synthetic */ Object a(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        Log.e("PhenotypeFlag", "Invalid long value for " + this.f14703b + ": " + obj.toString());
        return null;
    }
}
