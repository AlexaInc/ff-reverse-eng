package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class b implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private final transient com.squareup.wire.e f22718a;

    public final byte[] i() {
        return this.f22718a.f(this);
    }

    public java.lang.String toString() {
        return this.f22718a.h(this);
    }

    protected final java.lang.Object writeReplace() throws java.io.ObjectStreamException {
        return new com.squareup.wire.c(i(), getClass());
    }
}
