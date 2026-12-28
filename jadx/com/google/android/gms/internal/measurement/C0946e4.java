package com.google.android.gms.internal.measurement;

import android.util.Log;

/* renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
final class C0946e4 extends AbstractC1000k4 {
    C0946e4(C0973h4 c0973h4, String str, Boolean bool, boolean z5) {
        super(c0973h4, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1000k4
    final /* synthetic */ Object a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (D3.f14252c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (D3.f14253d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        Log.e("PhenotypeFlag", "Invalid boolean value for " + this.f14703b + ": " + obj.toString());
        return null;
    }
}
