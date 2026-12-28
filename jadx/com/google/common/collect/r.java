package com.google.common.collect;

import java.util.Comparator;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class r implements Comparator {
    protected r() {
    }

    public static r a(Comparator comparator) {
        return comparator instanceof r ? (r) comparator : new f(comparator);
    }

    public r b(X4.c cVar) {
        return new c(cVar, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(Object obj, Object obj2);
}
