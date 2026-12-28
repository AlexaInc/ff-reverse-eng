package com.google.android.gms.internal.measurement;

/* loaded from: /home/user/ff_apk/classes.dex */
public final class L extends com.google.android.gms.internal.measurement.AbstractC1462x {
    @Override // com.google.android.gms.internal.measurement.AbstractC1462x
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        if (str == null || str.isEmpty() || !x12.h(str)) {
            throw new java.lang.IllegalArgumentException(java.lang.String.format("Command not found: %s", str));
        }
        com.google.android.gms.internal.measurement.InterfaceC1407q d9 = x12.d(str);
        if (d9 instanceof com.google.android.gms.internal.measurement.AbstractC1346j) {
            return ((com.google.android.gms.internal.measurement.AbstractC1346j) d9).a(x12, list);
        }
        throw new java.lang.IllegalArgumentException(java.lang.String.format("Function %s is not defined", str));
    }
}
