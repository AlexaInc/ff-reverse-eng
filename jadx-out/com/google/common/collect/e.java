package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class e {
    static java.lang.StringBuilder a(int i9) {
        com.google.common.collect.d.b(i9, "size");
        return new java.lang.StringBuilder((int) java.lang.Math.min(i9 * 8, 1073741824L));
    }
}
