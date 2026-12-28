package com.google.common.collect;

import java.util.NoSuchElementException;

/* loaded from: /home/user/ff_latest_extract/base/classes.dex */
public abstract class b extends z {

    /* renamed from: a, reason: collision with root package name */
    private EnumC0193b f18284a = EnumC0193b.NOT_READY;

    /* renamed from: b, reason: collision with root package name */
    private Object f18285b;

    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18286a;

        static {
            int[] iArr = new int[EnumC0193b.values().length];
            f18286a = iArr;
            try {
                iArr[EnumC0193b.DONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18286a[EnumC0193b.READY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: com.google.common.collect.b$b, reason: collision with other inner class name */
    private enum EnumC0193b {
        READY,
        NOT_READY,
        DONE,
        FAILED
    }

    protected b() {
    }

    private boolean c() {
        this.f18284a = EnumC0193b.FAILED;
        this.f18285b = a();
        if (this.f18284a == EnumC0193b.DONE) {
            return false;
        }
        this.f18284a = EnumC0193b.READY;
        return true;
    }

    protected abstract Object a();

    protected final Object b() {
        this.f18284a = EnumC0193b.DONE;
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        X4.h.m(this.f18284a != EnumC0193b.FAILED);
        int i5 = a.f18286a[this.f18284a.ordinal()];
        if (i5 == 1) {
            return false;
        }
        if (i5 != 2) {
            return c();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f18284a = EnumC0193b.NOT_READY;
        Object a5 = p.a(this.f18285b);
        this.f18285b = null;
        return a5;
    }
}
