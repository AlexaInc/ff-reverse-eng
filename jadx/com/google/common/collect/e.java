package com.google.common.collect;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class e {
    static StringBuilder a(int i5) {
        d.b(i5, "size");
        return new StringBuilder((int) Math.min(i5 * 8, 1073741824L));
    }
}
