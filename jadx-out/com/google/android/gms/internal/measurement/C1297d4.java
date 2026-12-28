package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.d4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1297d4 extends com.google.android.gms.internal.measurement.AbstractC1360k4 {
    C1297d4(com.google.android.gms.internal.measurement.C1333h4 c1333h4, java.lang.String str, java.lang.Long l9, boolean z9) {
        super(c1333h4, str, l9, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1360k4
    final /* synthetic */ java.lang.Object a(java.lang.Object obj) {
        if (obj instanceof java.lang.Long) {
            return (java.lang.Long) obj;
        }
        if (obj instanceof java.lang.String) {
            try {
                return java.lang.Long.valueOf(java.lang.Long.parseLong((java.lang.String) obj));
            } catch (java.lang.NumberFormatException unused) {
            }
        }
        android.util.Log.e("PhenotypeFlag", "Invalid long value for " + this.f17786b + ": " + obj.toString());
        return null;
    }
}
