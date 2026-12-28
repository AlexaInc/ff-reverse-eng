package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class j0 extends java.lang.RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: a, reason: collision with root package name */
    private final java.util.List f21622a;

    public j0(com.google.crypto.tink.shaded.protobuf.O o9) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f21622a = null;
    }

    public com.google.crypto.tink.shaded.protobuf.A a() {
        return new com.google.crypto.tink.shaded.protobuf.A(getMessage());
    }
}
