package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class W0 implements com.google.android.gms.internal.play_billing.InterfaceC1494b2 {
    protected int zza = 0;

    protected static void f(java.lang.Iterable iterable, java.util.List list) {
        byte[] bArr = com.google.android.gms.internal.play_billing.L1.f18324b;
        int size = ((java.util.Collection) iterable).size();
        if (list instanceof java.util.ArrayList) {
            ((java.util.ArrayList) list).ensureCapacity(list.size() + size);
        } else if (list instanceof com.google.android.gms.internal.play_billing.C1534j2) {
            ((com.google.android.gms.internal.play_billing.C1534j2) list).d(list.size() + size);
        }
        int size2 = list.size();
        java.util.List list2 = (java.util.List) iterable;
        int size3 = list2.size();
        for (int i9 = 0; i9 < size3; i9++) {
            java.lang.Object obj = list2.get(i9);
            if (obj == null) {
                java.lang.String str = "Element at index " + (list.size() - size2) + " is null.";
                int size4 = list.size();
                while (true) {
                    size4--;
                    if (size4 < size2) {
                        throw new java.lang.NullPointerException(str);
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
            int h9 = h();
            byte[] bArr = new byte[h9];
            int i9 = com.google.android.gms.internal.play_billing.AbstractC1572r1.f18650d;
            com.google.android.gms.internal.play_billing.C1558o1 c1558o1 = new com.google.android.gms.internal.play_billing.C1558o1(bArr, 0, h9);
            a(c1558o1);
            c1558o1.e();
            return bArr;
        } catch (java.io.IOException e9) {
            throw new java.lang.RuntimeException("Serializing " + getClass().getName() + " to a byte array threw an IOException (should never happen).", e9);
        }
    }

    abstract int c(com.google.android.gms.internal.play_billing.InterfaceC1544l2 interfaceC1544l2);
}
