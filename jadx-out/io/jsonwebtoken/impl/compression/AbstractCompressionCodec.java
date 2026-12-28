package io.jsonwebtoken.impl.compression;

/* loaded from: /home/user/ff_apk/classes3.dex */
public abstract class AbstractCompressionCodec implements io.jsonwebtoken.CompressionCodec {

    interface StreamWrapper {
        java.io.OutputStream wrap(java.io.OutputStream outputStream) throws java.io.IOException;
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public final byte[] compress(byte[] bArr) {
        io.jsonwebtoken.lang.Assert.notNull(bArr, "payload cannot be null.");
        try {
            return doCompress(bArr);
        } catch (java.io.IOException e9) {
            throw new io.jsonwebtoken.CompressionException("Unable to compress payload.", e9);
        }
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public final byte[] decompress(byte[] bArr) {
        io.jsonwebtoken.lang.Assert.notNull(bArr, "compressed bytes cannot be null.");
        try {
            return doDecompress(bArr);
        } catch (java.io.IOException e9) {
            throw new io.jsonwebtoken.CompressionException("Unable to decompress bytes.", e9);
        }
    }

    protected abstract byte[] doCompress(byte[] bArr) throws java.io.IOException;

    protected abstract byte[] doDecompress(byte[] bArr) throws java.io.IOException;

    byte[] readAndClose(java.io.InputStream inputStream) throws java.io.IOException {
        byte[] bArr = new byte[512];
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(512);
        try {
            int read = inputStream.read(bArr);
            while (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
                read = inputStream.read(bArr);
            }
            io.jsonwebtoken.lang.Objects.nullSafeClose(inputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (java.lang.Throwable th) {
            io.jsonwebtoken.lang.Objects.nullSafeClose(inputStream);
            throw th;
        }
    }

    byte[] writeAndClose(byte[] bArr, io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper streamWrapper) throws java.io.IOException {
        java.io.ByteArrayOutputStream byteArrayOutputStream = new java.io.ByteArrayOutputStream(512);
        java.io.OutputStream wrap = streamWrapper.wrap(byteArrayOutputStream);
        try {
            wrap.write(bArr);
            wrap.flush();
            io.jsonwebtoken.lang.Objects.nullSafeClose(wrap);
            return byteArrayOutputStream.toByteArray();
        } catch (java.lang.Throwable th) {
            io.jsonwebtoken.lang.Objects.nullSafeClose(wrap);
            throw th;
        }
    }
}
