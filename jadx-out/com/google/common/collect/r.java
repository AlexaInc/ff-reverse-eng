package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class r implements java.util.Comparator {
    protected r() {
    }

    public static com.google.common.collect.r a(java.util.Comparator comparator) {
        return comparator instanceof com.google.common.collect.r ? (com.google.common.collect.r) comparator : new com.google.common.collect.f(comparator);
    }

    public com.google.common.collect.r b(X4.c cVar) {
        return new com.google.common.collect.c(cVar, this);
    }

    @Override // java.util.Comparator
    public abstract int compare(java.lang.Object obj, java.lang.Object obj2);
}
