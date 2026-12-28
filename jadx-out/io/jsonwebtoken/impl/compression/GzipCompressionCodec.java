package io.jsonwebtoken.impl.compression;

/* loaded from: /home/user/ff_apk/classes3.dex */
public class GzipCompressionCodec extends io.jsonwebtoken.impl.compression.AbstractCompressionCodec implements io.jsonwebtoken.CompressionCodec {
    private static final java.lang.String GZIP = "GZIP";
    private static final io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper WRAPPER = new io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper() { // from class: io.jsonwebtoken.impl.compression.GzipCompressionCodec.1
        @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec.StreamWrapper
        public java.io.OutputStream wrap(java.io.OutputStream outputStream) throws java.io.IOException {
            return new java.util.zip.GZIPOutputStream(outputStream);
        }
    };

    @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec
    protected byte[] doCompress(byte[] bArr) throws java.io.IOException {
        return writeAndClose(bArr, WRAPPER);
    }

    @Override // io.jsonwebtoken.impl.compression.AbstractCompressionCodec
    protected byte[] doDecompress(byte[] bArr) throws java.io.IOException {
        return readAndClose(new java.util.zip.GZIPInputStream(new java.io.ByteArrayInputStream(bArr)));
    }

    @Override // io.jsonwebtoken.CompressionCodec
    public java.lang.String getAlgorithmName() {
        return GZIP;
    }
}
