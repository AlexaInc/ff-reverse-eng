package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1315f4 extends com.google.android.gms.internal.measurement.AbstractC1360k4 {
    C1315f4(com.google.android.gms.internal.measurement.C1333h4 c1333h4, java.lang.String str, java.lang.Double d9, boolean z9) {
        super(c1333h4, "measurement.test.double_flag", d9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1360k4
    final /* synthetic */ java.lang.Object a(java.lang.Object obj) {
        if (obj instanceof java.lang.Double) {
            return (java.lang.Double) obj;
        }
        if (obj instanceof java.lang.Float) {
            return java.lang.Double.valueOf(((java.lang.Float) obj).doubleValue());
        }
        if (obj instanceof java.lang.String) {
            try {
                return java.lang.Double.valueOf(java.lang.Double.parseDouble((java.lang.String) obj));
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        android.util.Log.e("PhenotypeFlag", "Invalid double value for " + this.f17786b + ": " + obj.toString());
        return null;
    }
}
