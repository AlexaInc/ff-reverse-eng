package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public final class UnsafeByteOperations {
    private UnsafeByteOperations() {
    }

    public static com.google.protobuf.ByteString unsafeWrap(byte[] bArr) {
        return com.google.protobuf.ByteString.wrap(bArr);
    }

    public static void unsafeWriteTo(com.google.protobuf.ByteString byteString, com.google.protobuf.ByteOutput byteOutput) throws java.io.IOException {
        byteString.writeTo(byteOutput);
    }

    public static com.google.protobuf.ByteString unsafeWrap(byte[] bArr, int i9, int i10) {
        return com.google.protobuf.ByteString.wrap(bArr, i9, i10);
    }

    public static com.google.protobuf.ByteString unsafeWrap(java.nio.ByteBuffer byteBuffer) {
        return com.google.protobuf.ByteString.wrap(byteBuffer);
    }
}
