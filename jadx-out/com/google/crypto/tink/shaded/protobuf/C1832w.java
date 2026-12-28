package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
class C1832w implements com.google.crypto.tink.shaded.protobuf.N {

    /* renamed from: a, reason: collision with root package name */
    private static final com.google.crypto.tink.shaded.protobuf.C1832w f21785a = new com.google.crypto.tink.shaded.protobuf.C1832w();

    private C1832w() {
    }

    public static com.google.crypto.tink.shaded.protobuf.C1832w a() {
        return f21785a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public boolean isSupported(java.lang.Class cls) {
        return com.google.crypto.tink.shaded.protobuf.AbstractC1833x.class.isAssignableFrom(cls);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.N
    public com.google.crypto.tink.shaded.protobuf.M messageInfoFor(java.lang.Class cls) {
        if (!com.google.crypto.tink.shaded.protobuf.AbstractC1833x.class.isAssignableFrom(cls)) {
            throw new java.lang.IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (com.google.crypto.tink.shaded.protobuf.M) com.google.crypto.tink.shaded.protobuf.AbstractC1833x.p(cls.asSubclass(com.google.crypto.tink.shaded.protobuf.AbstractC1833x.class)).e();
        } catch (java.lang.Exception e9) {
            throw new java.lang.RuntimeException("Unable to get message info for " + cls.getName(), e9);
        }
    }
}
