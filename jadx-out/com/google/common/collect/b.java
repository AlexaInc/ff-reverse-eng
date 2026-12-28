package com.google.common.collect;

/* loaded from: /home/user/ff_apk/classes.dex */
public abstract class b extends com.google.common.collect.z {

    /* renamed from: a, reason: collision with root package name */
    private com.google.common.collect.b.EnumC0261b f21367a = com.google.common.collect.b.EnumC0261b.NOT_READY;

    /* renamed from: b, reason: collision with root package name */
    private java.lang.Object f21368b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f21369a;

        static {
            int[] iArr = new int[com.google.common.collect.b.EnumC0261b.values().length];
            f21369a = iArr;
            try {
                iArr[com.google.common.collect.b.EnumC0261b.DONE.ordinal()] = 1;
            } catch (java.lang.NoSuchFieldError unused) {
            }
            try {
                f21369a[com.google.common.collect.b.EnumC0261b.READY.ordinal()] = 2;
            } catch (java.lang.NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.google.common.collect.b$b, reason: collision with other inner class name */
    private enum EnumC0261b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.f21367a = com.google.common.collect.b.EnumC0261b.FAILED;
        this.f21368b = a();
        if (this.f21367a == com.google.common.collect.b.EnumC0261b.DONE) {
            return false;
        }
        this.f21367a = com.google.common.collect.b.EnumC0261b.READY;
        return true;
    }

    protected abstract java.lang.Object a();

    protected final java.lang.Object b() {
        this.f21367a = com.google.common.collect.b.EnumC0261b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        X4.h.m(this.f21367a != com.google.common.collect.b.EnumC0261b.FAILED);
        int i9 = com.google.common.collect.b.a.f21369a[this.f21367a.ordinal()];
        if (i9 == 1) {
            return false;
        }
        if (i9 != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final java.lang.Object next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException();
        }
        this.f21367a = com.google.common.collect.b.EnumC0261b.NOT_READY;
        java.lang.Object a9 = com.google.common.collect.p.a(this.f21368b);
        this.f21368b = null;
        return a9;
    }
}
