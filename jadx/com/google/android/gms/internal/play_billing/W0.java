package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class W0 implements InterfaceC1134b2 {
    protected int zza = 0;

    protected static void f(Iterable iterable, List list) {
        byte[] bArr = L1.f15241b;
        int size = ((Collection) iterable).size();
        if (list instanceof ArrayList) {
            ((ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof C1174j2) {
            ((C1174j2) list).d(list.size() + size);
        }
        int size2 = list.size();
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i5 = 0; i5 < size3; i5++) {
            Object obj = list2.get(i5);
            if (obj == null) {
                String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new NullPointerException(str);
                    }
                    list.remove(size4);
                }
            } else {
                list.add(obj);
            }
        }
    }

    public final byte[] b() {
        try {
            int h5 = h();
            byte[] bArr = new byte[h5];
            int i5 = AbstractC1212r1.f15567d;
            C1198o1 c1198o1 = new C1198o1(bArr, 0, h5);
            a(c1198o1);
            c1198o1.e();
            return bArr;
        } catch (IOException e5) {
            throw new RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e5);
        }
    }

    abstract int c(InterfaceC1184l2 interfaceC1184l2);
}
