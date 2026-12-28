package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class AbstractC1404p4 implements com.google.android.gms.internal.measurement.InterfaceC1460w5 {
    private static void f(java.util.List list, int i9) {
        java.lang.String str = "Element at index " + (list.size() - i9) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size < i9) {
                throw new java.lang.NullPointerException(str);
            }
            list.remove(size);
        }
    }

    protected static void j(java.lang.Iterable iterable, java.util.List list) {
        byte[] bArr = com.google.android.gms.internal.measurement.AbstractC1325g5.f17717b;
        iterable.getClass();
        if (iterable instanceof com.google.android.gms.internal.measurement.E5) {
            list.addAll((java.util.Collection) iterable);
            return;
        }
        if (iterable instanceof java.util.Collection) {
            int size = ((java.util.Collection) iterable).size();
            if (list instanceof java.util.ArrayList) {
                ((java.util.ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof com.google.android.gms.internal.measurement.G5) {
                ((com.google.android.gms.internal.measurement.G5) list).d(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof java.util.List) || !(iterable instanceof java.util.RandomAccess)) {
            for (java.lang.Object obj : iterable) {
                if (obj == null) {
                    f(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        java.util.List list2 = (java.util.List) iterable;
        int size3 = list2.size();
        for (int i9 = 0; i9 < size3; i9++) {
            java.lang.Object obj2 = list2.get(i9);
            if (obj2 == null) {
                f(list, size2);
            }
            list.add(obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1460w5
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC1460w5 C(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public abstract com.google.android.gms.internal.measurement.AbstractC1404p4 g(byte[] bArr, int i9, int i10);

    public abstract com.google.android.gms.internal.measurement.AbstractC1404p4 h(byte[] bArr, int i9, int i10, com.google.android.gms.internal.measurement.P4 p42);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1460w5
    public final /* synthetic */ com.google.android.gms.internal.measurement.InterfaceC1460w5 r(byte[] bArr, com.google.android.gms.internal.measurement.P4 p42) {
        return h(bArr, 0, bArr.length, p42);
    }
}
