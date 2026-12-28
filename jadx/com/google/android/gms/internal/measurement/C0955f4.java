package com.google.android.gms.internal.measurement;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0955f4 extends AbstractC1000k4 {
    C0955f4(C0973h4 c0973h4, String str, Double d5, boolean z5) {
        super(c0973h4, "measurement.test.double_flag", d5, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k4
    final /* synthetic */ Object a(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        Log.e("PhenotypeFlag", "Invalid double value for " + this.f14703b + ": " + obj.toString());
        return null;
    }
}
