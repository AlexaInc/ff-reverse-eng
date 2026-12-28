package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.a, reason: case insensitive filesystem */
/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractC1811a implements com.google.crypto.tink.shaded.protobuf.O {
    protected int memoizedHashCode = 0;

    /* renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0268a implements com.google.crypto.tink.shaded.protobuf.O.a {
        protected static com.google.crypto.tink.shaded.protobuf.j0 b(com.google.crypto.tink.shaded.protobuf.O o9) {
            return new com.google.crypto.tink.shaded.protobuf.j0(o9);
        }
    }

    private java.lang.String c(java.lang.String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    abstract int b(com.google.crypto.tink.shaded.protobuf.e0 e0Var);

    com.google.crypto.tink.shaded.protobuf.j0 d() {
        return new com.google.crypto.tink.shaded.protobuf.j0(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            com.google.crypto.tink.shaded.protobuf.AbstractC1821k U8 = com.google.crypto.tink.shaded.protobuf.AbstractC1821k.U(bArr);
            a(U8);
            U8.c();
            return bArr;
        } catch (java.io.IOException e9) {
            throw new java.lang.RuntimeException(c("byte array"), e9);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.O
    public com.google.crypto.tink.shaded.protobuf.AbstractC1818h toByteString() {
        try {
            com.google.crypto.tink.shaded.protobuf.AbstractC1818h.C0269h n9 = com.google.crypto.tink.shaded.protobuf.AbstractC1818h.n(getSerializedSize());
            a(n9.b());
            return n9.a();
        } catch (java.io.IOException e9) {
            throw new java.lang.RuntimeException(c("ByteString"), e9);
        }
    }
}
