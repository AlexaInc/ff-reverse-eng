package com.squareup.wire;

/* loaded from: /home/user/ff_apk/classes3.dex */
final class c implements java.io.Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: a, reason: collision with root package name */
    private final byte[] f22719a;

    /* renamed from: b, reason: collision with root package name */
    private final java.lang.Class f22720b;

    public c(byte[] bArr, java.lang.Class cls) {
        this.f22719a = bArr;
        this.f22720b = cls;
    }

    java.lang.Object readResolve() throws java.io.ObjectStreamException {
        try {
            return com.squareup.wire.e.g(this.f22720b).c(this.f22719a);
        } catch (java.io.IOException e9) {
            throw new java.io.StreamCorruptedException(e9.getMessage());
        }
    }
}
