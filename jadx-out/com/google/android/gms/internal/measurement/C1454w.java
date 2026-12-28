package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public final class C1454w extends com.google.android.gms.internal.measurement.AbstractC1462x {
    public C1454w() {
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_AND);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_LEFT_SHIFT);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_NOT);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_OR);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_RIGHT_SHIFT);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f18012a.add(com.google.android.gms.internal.measurement.N.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC1462x
    public final com.google.android.gms.internal.measurement.InterfaceC1407q a(java.lang.String str, com.google.android.gms.internal.measurement.X1 x12, java.util.List list) {
        com.google.android.gms.internal.measurement.N n9 = com.google.android.gms.internal.measurement.N.ADD;
        switch (com.google.android.gms.internal.measurement.AbstractC1473y2.e(str).ordinal()) {
            case 4:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_AND.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) & com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue())));
            case 5:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) << ((int) (com.google.android.gms.internal.measurement.AbstractC1473y2.d(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) & 31))));
            case 6:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_NOT.name(), 1, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(~com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue())));
            case 7:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_OR.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) | com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue())));
            case 8:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) >> ((int) (com.google.android.gms.internal.measurement.AbstractC1473y2.d(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) & 31))));
            case 9:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.d(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) >>> ((int) (com.google.android.gms.internal.measurement.AbstractC1473y2.d(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue()) & 31))));
            case 10:
                com.google.android.gms.internal.measurement.AbstractC1473y2.h(com.google.android.gms.internal.measurement.N.BITWISE_XOR.name(), 2, list);
                return new com.google.android.gms.internal.measurement.C1337i(java.lang.Double.valueOf(com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(0)).d().doubleValue()) ^ com.google.android.gms.internal.measurement.AbstractC1473y2.b(x12.b((com.google.android.gms.internal.measurement.InterfaceC1407q) list.get(1)).d().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
