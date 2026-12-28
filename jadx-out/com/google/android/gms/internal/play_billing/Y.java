package com.google.android.gms.internal.play_billing;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class Y {
    static int a(java.util.Set set) {
        java.util.Iterator it = set.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            java.lang.Object next = it.next();
            i9 += next != null ? next.hashCode() : 0;
        }
        return i9;
    }
}
