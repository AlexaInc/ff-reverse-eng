package com.google.android.gms.internal.measurement;

import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public final class L extends AbstractC1102x {
    @Override // com.google.android.gms.internal.measurement.AbstractC1102x
    public final InterfaceC1047q a(String str, X1 x12, List list) {
        if (str == null || str.isEmpty() || !x12.h(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC1047q d5 = x12.d(str);
        if (d5 instanceof AbstractC0986j) {
            return ((AbstractC0986j) d5).a(x12, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
