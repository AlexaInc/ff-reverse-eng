package com.google.crypto.tink.shaded.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class A extends java.io.IOException {
    private static final long serialVersionUID = -1616151763072450476L;

    /* renamed from: a, reason: collision with root package name */
    private com.google.crypto.tink.shaded.protobuf.O f21501a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f21502b;

    public static class a extends com.google.crypto.tink.shaded.protobuf.A {
        private static final long serialVersionUID = 3283890091615336259L;

        public a(java.lang.String str) {
            super(str);
        }
    }

    public A(java.lang.String str) {
        super(str);
        this.f21501a = null;
    }

    static com.google.crypto.tink.shaded.protobuf.A b() {
        return new com.google.crypto.tink.shaded.protobuf.A("Protocol message end-group tag did not match expected tag.");
    }

    static com.google.crypto.tink.shaded.protobuf.A c() {
        return new com.google.crypto.tink.shaded.protobuf.A("Protocol message contained an invalid tag (zero).");
    }

    static com.google.crypto.tink.shaded.protobuf.A d() {
        return new com.google.crypto.tink.shaded.protobuf.A("Protocol message had invalid UTF-8.");
    }

    static com.google.crypto.tink.shaded.protobuf.A.a e() {
        return new com.google.crypto.tink.shaded.protobuf.A.a("Protocol message tag had invalid wire type.");
    }

    static com.google.crypto.tink.shaded.protobuf.A f() {
        return new com.google.crypto.tink.shaded.protobuf.A("CodedInputStream encountered a malformed varint.");
    }

    static com.google.crypto.tink.shaded.protobuf.A g() {
        return new com.google.crypto.tink.shaded.protobuf.A("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static com.google.crypto.tink.shaded.protobuf.A h() {
        return new com.google.crypto.tink.shaded.protobuf.A("Failed to parse the message.");
    }

    static com.google.crypto.tink.shaded.protobuf.A i() {
        return new com.google.crypto.tink.shaded.protobuf.A("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
    }

    static com.google.crypto.tink.shaded.protobuf.A l() {
        return new com.google.crypto.tink.shaded.protobuf.A("Protocol message was too large.  May be malicious.  Use CodedInputStream.setSizeLimit() to increase the size limit.");
    }

    static com.google.crypto.tink.shaded.protobuf.A m() {
        return new com.google.crypto.tink.shaded.protobuf.A("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    boolean a() {
        return this.f21502b;
    }

    void j() {
        this.f21502b = true;
    }

    public com.google.crypto.tink.shaded.protobuf.A k(com.google.crypto.tink.shaded.protobuf.O o9) {
        this.f21501a = o9;
        return this;
    }

    public A(java.io.IOException iOException) {
        super(iOException.getMessage(), iOException);
        this.f21501a = null;
    }
}
