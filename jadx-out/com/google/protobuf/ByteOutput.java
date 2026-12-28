package com.google.protobuf;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class ByteOutput {
    public abstract void write(byte b9) throws java.io.IOException;

    public abstract void write(java.nio.ByteBuffer byteBuffer) throws java.io.IOException;

    public abstract void write(byte[] bArr, int i9, int i10) throws java.io.IOException;

    public abstract void writeLazy(java.nio.ByteBuffer byteBuffer) throws java.io.IOException;

    public abstract void writeLazy(byte[] bArr, int i9, int i10) throws java.io.IOException;
}
