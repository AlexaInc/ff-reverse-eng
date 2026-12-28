package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class AbstractC1044p4 implements InterfaceC1100w5 {
    private static void f(List list, int i5) {
        String str = "Element at index " + (list.size() - i5) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size < i5) {
                throw new NullPointerException(str);
            }
            list.remove(size);
        }
    }

    protected static void j(Iterable iterable, List list) {
        byte[] bArr = AbstractC0965g5.f14634b;
        iterable.getClass();
        if (iterable instanceof E5) {
            list.addAll((Collection) iterable);
            return;
        }
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof G5) {
                ((G5) list).d(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    f(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i5 = 0; i5 < size3; i5++) {
            Object obj2 = list2.get(i5);
            if (obj2 == null) {
                f(list, size2);
            }
            list.add(obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1100w5
    public final /* synthetic */ InterfaceC1100w5 C(byte[] bArr) {
        return g(bArr, 0, bArr.length);
    }

    public abstract AbstractC1044p4 g(byte[] bArr, int i5, int i6);

    public abstract AbstractC1044p4 h(byte[] bArr, int i5, int i6, P4 p42);

    @Override // com.google.android.gms.internal.measurement.InterfaceC1100w5
    public final /* synthetic */ InterfaceC1100w5 r(byte[] bArr, P4 p42) {
        return h(bArr, 0, bArr.length, p42);
    }
}
