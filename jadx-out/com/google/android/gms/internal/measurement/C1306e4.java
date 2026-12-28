package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
final class C1306e4 extends com.google.android.gms.internal.measurement.AbstractC1360k4 {
    C1306e4(com.google.android.gms.internal.measurement.C1333h4 c1333h4, java.lang.String str, java.lang.Boolean bool, boolean z9) {
        super(c1333h4, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1360k4
    final /* synthetic */ java.lang.Object a(java.lang.Object obj) {
        if (obj instanceof java.lang.Boolean) {
            return (java.lang.Boolean) obj;
        }
        if (obj instanceof java.lang.String) {
            java.lang.String str = (java.lang.String) obj;
            if (com.google.android.gms.internal.measurement.D3.f17335c.matcher(str).matches()) {
                return java.lang.Boolean.TRUE;
            }
            if (com.google.android.gms.internal.measurement.D3.f17336d.matcher(str).matches()) {
                return java.lang.Boolean.FALSE;
            }
        }
        android.util.Log.e("PhenotypeFlag", "Invalid boolean value for " + this.f17786b + ": " + obj.toString());
        return null;
    }
}
