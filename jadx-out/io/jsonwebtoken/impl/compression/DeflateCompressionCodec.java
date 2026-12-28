package io.jsonwebtoken.impl.compression;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class DeflateCompressionCodec extends io.jsonwebtoken.impl.compression.AbstractCompressionCodec {
    private static final java.lang.String DEFLATE = "DEF";
    private static final io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper WRAPPER = new io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper() { // from class: io.jsonwebtoken.impl.compression.DeflateCompressionCodec.1
        @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper
        public java.io.OutputStream wrap(java.io.OutputStream outputStream) {
            return new java.util.zip.DeflaterOutputStream(outputStream);
        }
    };

    @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec
    protected byte[] doCompress(byte[] bArr) throws java.io.IOException {
        return writeAndClose(bArr, WRAPPER);
    }

    @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec
    protected byte[] doDecompress(byte[] bArr) throws java.io.IOException {
        try {
            return readAndClose(new java.util.zip.InflaterInputStream(new java.io.ByteArrayInputStream(bArr)));
        } catch (java.io.IOException e9) {
            try {
                return doDecompressBackCompat(bArr);
            } catch (java.io.IOException unused) {
                throw e9;
            }
        }
    }

    byte[] doDecompressBackCompat(byte[] bArr) throws java.io.IOException {
        java.util.zip.InflaterOutputStream inflaterOutputStream;
        java.io.ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            java.io.ByteArrayOutputStream byteArrayOutputStream2 = new java.io.ByteArrayOutputStream();
            try {
                inflaterOutputStream = new java.util.zip.InflaterOutputStream(byteArrayOutputStream2);
                try {
                    inflaterOutputStream.write(bArr);
                    inflaterOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream2.toByteArray();
                    io.jsonwebtoken.lang.Objects.nullSafeClose(byteArrayOutputStream2, inflaterOutputStream);
                    return byteArray;
                } catch (java.lang.Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    io.jsonwebtoken.lang.Objects.nullSafeClose(byteArrayOutputStream, inflaterOutputStream);
                    throw th;
                }
            } catch (java.lang.Throwable th2) {
                th = th2;
                inflaterOutputStream = null;
            }
        } catch (java.lang.Throwable th3) {
            th = th3;
            inflaterOutputStream = null;
        }
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public java.lang.String getAlgorithmName() {
        return DEFLATE;
    }
}
